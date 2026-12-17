package com.coresu.manager.ui.component

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.InstallMobile
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.coresu.manager.ui.theme.isInDarkTheme

/**
 * Applies a frosted "Bubble Glass" translucent surface with an iridescent specular rim.
 */
@Composable
fun Modifier.bubbleGlassSurface(
    shape: Shape = RoundedCornerShape(28.dp),
    tint: Color = MaterialTheme.colorScheme.surfaceContainerHigh,
    isDark: Boolean = isInDarkTheme(),
): Modifier {
    val topAlpha = if (isDark) 0.56f else 0.72f
    val bottomAlpha = if (isDark) 0.36f else 0.52f
    val borderBrush = Brush.linearGradient(
        colors = listOf(
            Color.White.copy(alpha = if (isDark) 0.36f else 0.75f),
            Color(0xFF7DD3FC).copy(alpha = if (isDark) 0.24f else 0.38f),
            Color(0xFFC084FC).copy(alpha = if (isDark) 0.20f else 0.30f),
        )
    )
    return this
        .clip(shape)
        .background(
            brush = Brush.verticalGradient(
                colors = listOf(
                    tint.copy(alpha = topAlpha),
                    tint.copy(alpha = bottomAlpha),
                )
            ),
            shape = shape,
        )
        .border(
            border = BorderStroke(1.2.dp, borderBrush),
            shape = shape,
        )
}

/**
 * Tactile, spring-animated Bubble Glass pill button.
 */
@Composable
fun BubbleGlassPillButton(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    accentColor: Color = MaterialTheme.colorScheme.primary,
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
    enabled: Boolean = true,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && enabled) 0.93f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "BubblePillScale",
    )
    val haptic = LocalHapticFeedback.current
    LaunchedEffect(pressed) {
        if (pressed && enabled) {
            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        }
    }

    val isDark = isInDarkTheme()
    val pillBrush = Brush.linearGradient(
        colors = listOf(
            accentColor.copy(alpha = if (isDark) 0.28f else 0.20f),
            Color(0xFF7DD3FC).copy(alpha = if (isDark) 0.16f else 0.14f),
        )
    )
    val rimBrush = Brush.linearGradient(
        colors = listOf(
            Color.White.copy(alpha = if (isDark) 0.42f else 0.80f),
            accentColor.copy(alpha = 0.45f),
        )
    )

    Surface(
        modifier = modifier
            .scale(scale)
            .clip(CircleShape)
            .background(pillBrush, CircleShape)
            .border(1.1.dp, rimBrush, CircleShape)
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            ),
        color = Color.Transparent,
        contentColor = contentColor,
        shape = CircleShape,
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(accentColor.copy(alpha = if (isDark) 0.26f else 0.16f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = accentColor,
                    modifier = Modifier.size(18.dp),
                )
            }
            Spacer(modifier = Modifier.size(5.dp))
            Text(
                text = label,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = contentColor,
            )
        }
    }
}

/**
 * Bubble Glass quick-action menu row for the CoreSU Home screen.
 */
@Composable
fun BubbleGlassQuickMenuRow(
    onInstallClick: () -> Unit,
    onSuperuserClick: () -> Unit,
    onModuleClick: () -> Unit,
    onToolsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .bubbleGlassSurface(shape = RoundedCornerShape(28.dp))
            .padding(PaddingValues(horizontal = 10.dp, vertical = 10.dp)),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BubbleGlassPillButton(
            label = "Install",
            icon = Icons.Rounded.InstallMobile,
            onClick = onInstallClick,
            accentColor = Color(0xFF38BDF8),
            modifier = Modifier.weight(1f),
        )
        BubbleGlassPillButton(
            label = "Root",
            icon = Icons.Rounded.Shield,
            onClick = onSuperuserClick,
            accentColor = Color(0xFFA78BFA),
            modifier = Modifier.weight(1f),
        )
        BubbleGlassPillButton(
            label = "Modules",
            icon = Icons.Rounded.Extension,
            onClick = onModuleClick,
            accentColor = Color(0xFFF472B6),
            modifier = Modifier.weight(1f),
        )
        BubbleGlassPillButton(
            label = "Core",
            icon = Icons.Rounded.Build,
            onClick = onToolsClick,
            accentColor = Color(0xFF34D399),
            modifier = Modifier.weight(1f),
        )
    }
}
