package com.evenia.hippersonal.fiscalarqvore.core.model

/**
 * Modelo de dados para Fiscalização de Equipes de Podas e Supressão de Árvores (PSA).
 *
 * Regras de Garantia por equipe:
 * Pessoal: 1 Encarregado, 2 Operadores, 1 Motorista de veículo pesado, 3 Serventes
 * Equipamentos: 1 kit de Corda/Escada/Cone, 2 Equipamentos de corte, 1 Caminhão cabine
 */
data class Fiscal(
    val id: Int = 0,
    val titulo: String = "",
    val endereco: String = "",
    val preco: String = "",
    val pickPath: String = "",
    val quartos: String = "",
    val banheiros: String = "",
    val garagem: String = "",
    val tamanho: String = "",
    val pessoal: Pessoal = Pessoal(),
    val equipamentos: Equipamentos = Equipamentos(),
    val usuarios: Usuario = Usuario()
)

data class Pessoal(
    val encarregados: Int = 1,
    val operadores: Int = 2,
    val motoristas: Int = 1,
    val serventes: Int = 3
)

data class Equipamentos(
    val kitCordaEscadaCone: Int = 1,
    val equipamentosDeCorte: Int = 2,
    val caminhoCabine: Int = 1
)

data class Usuario(
    val nome: String = "",
    val fotoPerfil: String = "profile"
)
