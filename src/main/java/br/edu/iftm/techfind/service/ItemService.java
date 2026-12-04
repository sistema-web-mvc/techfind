package br.edu.iftm.techfind.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import br.edu.iftm.techfind.model.Item;
import br.edu.iftm.techfind.repository.ItemRepository;

@Service
public class ItemService {

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public List<Item> listarTodos() {
        return itemRepository.findAll();
    }

    // Se a busca vier vazia, mostra todos os itens
    public List<Item> buscar(String termo) {
        if (termo == null || termo.isBlank()) {
            return itemRepository.findAll();
        }
        return itemRepository.buscar(termo.trim());
    }

    public Optional<Item> buscarPorId(Long id) {
        return itemRepository.findById(id);
    }

    public Long cadastrar(Item item) {
        // Regra de negócio: não deixa publicar o mesmo item duas vezes
        if (itemRepository.existeIgual(item)) {
            throw new IllegalArgumentException(
                    "Este item já foi publicado com o mesmo título, local, data e e-mail.");
        }
        return itemRepository.insert(item);
    }

    public boolean atualizar(Item item) {
        return itemRepository.update(item) > 0;
    }

    public boolean excluir(Long id) {
        return itemRepository.deleteById(id) > 0;
    }

    public boolean marcarComoDevolvido(Long id) {
        return itemRepository.marcarComoDevolvido(id) > 0;
    }
}
