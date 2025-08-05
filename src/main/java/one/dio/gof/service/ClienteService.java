package one.dio.gof.service;

import one.dio.gof.model.Cliente;

/**
 * ClienteService fornece uma interface que define o padrão <b>Strategy</b> para gerenciar operações relacionadas a
 * clientes na aplicação.
 * Define o contrato que qualquer classe que implementa esta interface deve seguir para manipular dados de clientes
 * e funcionalidades relacionadas.
 *
 * @author ju-c-lopes
 */


public interface ClienteService {

    Iterable<Cliente> buscarTodos();

    Cliente buscarPorId(Long id);

    void inserir(Cliente cliente);

    void atualizar(Long id, Cliente cliente);

    void deletar(Long id);
}
