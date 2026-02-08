package com.sport.sportify

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun SquadComponent(modifier: Modifier = Modifier) {

    val config = LocalConfiguration.current
    val screenHeight = config.screenHeightDp.dp

    Column {
        Spacer(Modifier.height(screenHeight * 0.15f))

        Box(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(screenHeight * 0.8f),
        ) {

            Image(
                painter = painterResource(R.drawable.board),
                contentDescription = null,
                modifier = Modifier.matchParentSize(),
                contentScale = ContentScale.Crop
            )
            PlayerComponent(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .offset(y = (-16).dp)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp)
                    .align(Alignment.BottomCenter)
                    .offset(y = (-128).dp),
            ) {
                PlayerComponent(Modifier.offset(y = (-64).dp))
                Spacer(Modifier.weight(1f))
                PlayerComponent(Modifier.offset(y = (-16).dp))
                Spacer(Modifier.weight(1f))
                PlayerComponent(Modifier.offset(y = (-16).dp))
                Spacer(Modifier.weight(1f))
                PlayerComponent(Modifier.offset(y = (-64).dp))
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp)
                    .align(Alignment.Center)
                    .offset(y = (-64).dp),
            ) {
                PlayerComponent(Modifier.offset(y = (-16).dp))
                Spacer(Modifier.weight(1f))
                PlayerComponent(Modifier.offset(y = (32).dp))
                Spacer(Modifier.weight(1f))
                PlayerComponent(Modifier.offset(y = (32).dp))
                Spacer(Modifier.weight(1f))
                PlayerComponent(Modifier.offset(y = (-16).dp))
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp)
                    .align(Alignment.TopCenter)
                    .offset(y = (64).dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(Modifier.weight(1f))
                PlayerComponent(Modifier.offset(y = (32).dp))
                Spacer(Modifier.weight(1f))
                PlayerComponent(Modifier.offset(y = (32).dp))
                Spacer(Modifier.weight(1f))

            }

        }
    }
}
