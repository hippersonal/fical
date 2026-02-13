package com.evenia.hippersonal.fiscalarqvore.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import com.evenia.hippersonal.fiscalarqvore.R
import com.evenia.hippersonal.fiscalarqvore.core.model.Fiscal
import com.evenia.hippersonal.fiscalarqvore.ui.components.CategoryRow
import com.evenia.hippersonal.fiscalarqvore.ui.components.FiscalCard
import com.evenia.hippersonal.fiscalarqvore.ui.components.HeaderSection
import com.evenia.hippersonal.fiscalarqvore.ui.components.SearchRow

/**
 * Retorna uma lista de dados fictícios de vistorias para demonstração.
 */
fun sampleProperties(): List<Fiscal> {
    return listOf(
        Fiscal(
            id = 1,
            titulo = "Poda Preventiva - Zona Norte",
            endereco = "Av. Brasil, 1500 - Zona Norte",
            preco = "Equipe A",
            pickPath = "pic_1",
            quartos = "1 Enc.",
            banheiros = "2 Oper.",
            garagem = "1 Mot.",
            tamanho = "3 Serv."
        ),
        Fiscal(
            id = 2,
            titulo = "Supressão Emergencial - Centro",
            endereco = "Rua das Flores, 320 - Centro",
            preco = "Equipe B",
            pickPath = "pic_2",
            quartos = "1 Enc.",
            banheiros = "2 Oper.",
            garagem = "1 Mot.",
            tamanho = "3 Serv."
        ),
        Fiscal(
            id = 3,
            titulo = "Poda de Manutenção - Zona Sul",
            endereco = "Rua Ipê Amarelo, 88 - Zona Sul",
            preco = "Equipe C",
            pickPath = "pic_3",
            quartos = "1 Enc.",
            banheiros = "2 Oper.",
            garagem = "1 Mot.",
            tamanho = "3 Serv."
        ),
        Fiscal(
            id = 4,
            titulo = "Supressão Programada - Zona Leste",
            endereco = "Av. Paulista, 1200 - Zona Leste",
            preco = "Equipe D",
            pickPath = "pic_4",
            quartos = "1 Enc.",
            banheiros = "2 Oper.",
            garagem = "1 Mot.",
            tamanho = "3 Serv."
        )
    )
}

/**
 * Tela principal usando LazyColumn.
 * Ordem: HeaderSection, Spacer, SearchRow, Spacer, CategoryRow, Spacer,
 * lista de vistorias com FiscalCard.
 * Aplica statusBarsPadding e fundo lightGrey.
 */
@Composable
fun MainScreen() {
    val items = sampleProperties()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(id = R.color.lightGrey))
            .statusBarsPadding()
    ) {
        item {
            Spacer(modifier = Modifier.height(16.dp))
            HeaderSection()
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))
            SearchRow()
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))
            CategoryRow()
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }

        items(items) { fiscal ->
            FiscalCard(item = fiscal)
        }

        // Espaço extra no final para a barra de navegação flutuante
        item {
            Spacer(modifier = Modifier.height(100.dp))
        }
    }
}
