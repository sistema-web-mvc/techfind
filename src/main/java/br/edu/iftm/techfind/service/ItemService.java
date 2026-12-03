package br.edu.iftm.techfind.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import br.edu.iftm.techfind.exception.ItemNaoEncontradoException;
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

    public Optional<Item> buscarPorId(Long id) {
        return itemRepository.findById(id);
    }

    public Long cadastrar(Item item) {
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

    public Item findById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ItemNaoEncontradoException("Item com ID " + id + " não foi encontrado."));
    }

    public void salvar(Item item) {
        validarRegraDeNegocio(item);
        if (item.getId() == null) {
            itemRepository.insert(item);
        } else {
            itemRepository.update(item);
        }
    }

    private void validarRegraDeNegocio(Item item) {
        if (item.getDataOcorrencia() != null && item.getDataOcorrencia().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("A data da ocorrência não pode ser posterior à data atual.");
        }
        if (itemRepository.existeDuplicado(item)) {
            throw new IllegalArgumentException("Já existe um item cadastrado com este mesmo título, tipo e data.");
        }
    }

    // Novo método para a listagem filtrada na rota GET /
    public List<Item> buscarComFiltro(String busca, String tipo, String ordem) {
        return itemRepository.buscarComFiltro(busca, tipo, ordem);
    }
}