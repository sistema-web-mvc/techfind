package br.edu.iftm.techfind.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import br.edu.iftm.techfind.model.Item;
import br.edu.iftm.techfind.model.TipoItem;
import br.edu.iftm.techfind.service.ItemService;

@Controller
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    // E4 · Busca (Felipe Nogueira): /?busca=texto chega aqui pelo @RequestParam
    @GetMapping("/")
    public String listar(@RequestParam(name = "busca", required = false) String busca, Model model) {
        model.addAttribute("itens", itemService.buscar(busca));
        model.addAttribute("busca", busca); // para o texto continuar na caixa depois de buscar
        return "home";
    }

    @GetMapping("/itens/{id}")
    public String detalhe(@PathVariable Long id, Model model) {
        Item item = itemService.buscarPorId(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item não encontrado"));
        model.addAttribute("item", item);
        return "detalhe-item";
    }

    // ===== E3 · Criar item (Alfredo) =====
    // Mostra o formulário vazio
    @GetMapping("/itens/novo")
    public String novo(Model model) {
        Item item = new Item();
        item.setTipo(TipoItem.PERDIDO); // já vem marcado "Perdi"
        model.addAttribute("item", item);
        return "form-item";
    }

    // Recebe o formulário preenchido e grava no banco
    // @Valid manda validar o Item; o BindingResult (logo depois dele) guarda os erros
    @PostMapping("/itens")
    public String criar(@Valid @ModelAttribute("item") Item item, BindingResult result,
            RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "form-item"; // volta para o formulário mostrando as mensagens
        }
        try {
            itemService.cadastrar(item);
        } catch (IllegalArgumentException e) {
            // E4 · Regra de negócio (Yamada): mostra o aviso embaixo do título
            result.rejectValue("titulo", "duplicado", e.getMessage());
            return "form-item";
        }
        redirect.addFlashAttribute("mensagem", "Item publicado com sucesso.");
        return "redirect:/"; // POST-Redirect-GET
    }

    // ===== E3 · Editar item (Yamada) =====
    // Mostra o formulário já preenchido com os dados do item
    @GetMapping("/itens/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        Item item = itemService.buscarPorId(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item não encontrado"));
        model.addAttribute("item", item);
        return "form-item";
    }

    // Recebe o formulário editado e atualiza no banco
    @PostMapping("/itens/{id}")
    public String atualizar(@PathVariable Long id, @Valid @ModelAttribute("item") Item item,
            BindingResult result, RedirectAttributes redirect) {
        Item atual = itemService.buscarPorId(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item não encontrado"));
        item.setId(id); // antes do if: sem o id, o formulário com erro viraria "Publicar item"
        if (result.hasErrors()) {
            return "form-item";
        }
        // O formulário não tem o campo "devolvido": mantém o valor que já estava no banco
        item.setDevolvido(atual.isDevolvido());
        itemService.atualizar(item);
        redirect.addFlashAttribute("mensagem", "Item atualizado com sucesso.");
        return "redirect:/itens/" + id; // POST-Redirect-GET
    }

    // ===== E3 · Excluir item (Felipe Nogueira) =====
    // Exclui o item e volta para a lista com uma mensagem de sucesso
    @PostMapping("/itens/{id}/excluir")
    public String excluir(@PathVariable Long id, RedirectAttributes redirect) {
        // E4 · Erros (Alfredo): se nenhuma linha foi apagada, o item não existe → página 404
        if (!itemService.excluir(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Item não encontrado");
        }
        redirect.addFlashAttribute("mensagem", "Item excluído com sucesso.");
        return "redirect:/"; // POST-Redirect-GET
    }

    // ===== E3 · Marcar como devolvido (Luany) =====
    // Marca como devolvido e volta para o detalhe do mesmo item
    @PostMapping("/itens/{id}/devolver")
    public String devolver(@PathVariable Long id, RedirectAttributes redirect) {
        // E4 · Erros (Alfredo): item inexistente → página 404
        if (!itemService.marcarComoDevolvido(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Item não encontrado");
        }
        redirect.addFlashAttribute("mensagem", "Item marcado como devolvido.");
        return "redirect:/itens/" + id; // POST-Redirect-GET
    }

}
