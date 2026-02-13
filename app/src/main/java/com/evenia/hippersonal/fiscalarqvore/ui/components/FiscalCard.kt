package com.evenia.hippersonal.fiscalarqvore.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.evenia.hippersonal.fiscalarqvore.R
import com.evenia.hippersonal.fiscalarqvore.core.model.Fiscal
import com.evenia.hippersonal.fiscalarqvore.util.getDrawableId

/**
 * Cartão de fiscalização complexo:
 * - Raiz: Coluna com fundo branco e cantos arredondados (30dp)
 * - Seção de Imagem: Box com imagem do imóvel (via getDrawableId)
 * - Etiqueta de Preço: Box azul alinhado ao bottom dentro da imagem
 * - Seção de Informações: Título (negrito), Endereço (cinza), 4 MetaChips
 */
@Composable
fun FiscalCard(
    item: Fiscal,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val imageResId = getDrawableId(context, item.pickPath)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(30.dp))
            .background(colorResource(id = R.color.white))
    ) {
        // Seção de Imagem
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(12.dp)
                .clip(RoundedCornerShape(24.dp))
        ) {
            if (imageResId != 0) {
                Image(
                    painter = rememberAsyncImagePainter(model = imageResId),
                    contentDescription = item.titulo,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(24.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            // Etiqueta de Preço
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(8.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(colorResource(id = R.color.blue))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(
                    text = item.preco,
                    color = colorResource(id = R.color.white),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Seção de Informações
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 16.dp)
        ) {
            Text(
                text = item.titulo,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(id = R.color.black)
            )

            Text(
                text = item.endereco,
                fontSize = 13.sp,
                color = colorResource(id = R.color.grey),
                modifier = Modifier.padding(top = 4.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Linha de MetaChips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                MetaChip(icon = R.drawable.bed, text = item.quartos)
                Spacer(modifier = Modifier.width(8.dp))
                MetaChip(icon = R.drawable.bath, text = item.banheiros)
                Spacer(modifier = Modifier.width(8.dp))
                MetaChip(icon = R.drawable.garage, text = item.garagem)
                Spacer(modifier = Modifier.width(8.dp))
                MetaChip(icon = R.drawable.size, text = item.tamanho)
            }
        }
    }
}
