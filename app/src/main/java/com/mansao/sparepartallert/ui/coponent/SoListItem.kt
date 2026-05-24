package com.mansao.sparepartallert.ui.coponent

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mansao.sparepartallert.data.local.model.SparepartAllertData
@Composable
fun SoListItem(
    modifier: Modifier = Modifier,
    sparepartAllertData: SparepartAllertData,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp, horizontal = 4.dp),
        // Changed to Outlined Card for a sleek, cleaner modern layout surface
        colors = CardDefaults.outlinedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
        ),
        border = CardDefaults.outlinedCardBorder(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // --- TOP ROW: SO Number & Date ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = sparepartAllertData.soNumber,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary // Prominent brand color
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )

                // Added Date Display with Calendar Icon
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.DateRange,
                        contentDescription = "Date",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = sparepartAllertData.date.ifEmpty { "--/--/--" },
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // --- BOTTOM ROW: Machine Info & Bank Tag ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Machine Information Group
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Settings, // Gear icon fits industrial data/machines well
                        contentDescription = "Machine ID",
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "ID: ${sparepartAllertData.machineId}",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Medium
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // Bank selection rendered cleanly as a styled metadata badge
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                ) {
                    Text(
                        text = sparepartAllertData.bank,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

//@Composable
//fun AddressListItem(
//    address: AddressItem,
//    navigateToEditAddress: () -> Unit,
//    sharedViewModel: SharedViewModel
//) {
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 16.dp, vertical = 8.dp)
//    ) {
//        Column(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(16.dp)
//        ) {
//            Text(
//                text = address.title,
//                style = TextStyle(
//                    fontFamily = Roboto,
//                    fontWeight = FontWeight.ExtraBold,
//                    fontSize = 20.sp
//                ),
//                fontWeight = FontWeight.Bold,
//                modifier = Modifier.padding(bottom = 4.dp)
//            )
//            Text(
//                text = address.receiverName,
//                style = TextStyle(
//                    fontFamily = Rubik,
//                    fontWeight = FontWeight.Bold,
//                    fontSize = 16.sp
//                ),
//                fontWeight = FontWeight.Bold,
//                modifier = Modifier.padding(bottom = 4.dp)
//            )
//            Text(
//                text = address.fullAddress,
//                style = TextStyle(
//                    fontFamily = Inter,
//                    fontWeight = FontWeight.Medium,
//                    fontSize = 14.sp
//                ),
//                fontWeight = FontWeight.Normal,
//                modifier = Modifier.padding(bottom = 4.dp)
//            )
//            Text(
//                text = address.notes ?: "",
//
//                style = TextStyle(
//                    fontFamily = Roboto,
//                    fontWeight = FontWeight.Normal,
//                    fontSize = 14.sp
//                ),
//                fontWeight = FontWeight.Normal,
//                modifier = Modifier.padding(bottom = 8.dp)
//            )
//
//            Button(
//                onClick = {
//                    navigateToEditAddress()
//                    sharedViewModel.addAddressId(address.id)
//                },
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                Text(text = stringResource(id = R.string.edit))
//            }
//        }
//    }
//}

