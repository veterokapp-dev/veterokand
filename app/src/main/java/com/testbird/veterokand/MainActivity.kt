package com.testbird.veterokand

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF1E3434)
private val MutedInk = Color(0xFF6F817D)
private val Cream = Color(0xFFFFF9F3)
private val Teal = Color(0xFF28665E)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { VeterokAndApp() }
    }
}

@Composable
private fun VeterokAndApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var checkedIn by remember { mutableStateOf(false) }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Cream) {
            Column(modifier = Modifier.fillMaxSize()) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 22.dp)
                ) {
                    Spacer(Modifier.height(22.dp))
                    Header()
                    Spacer(Modifier.height(28.dp))
                    Greeting()
                    Spacer(Modifier.height(20.dp))
                    DailyBreath(checkedIn = checkedIn, onCheckIn = { checkedIn = true })
                    Spacer(Modifier.height(28.dp))
                    SectionTitle(title = "今日灵感", action = "查看全部")
                    Spacer(Modifier.height(12.dp))
                    InspirationRow()
                    Spacer(Modifier.height(28.dp))
                    SectionTitle(title = "我的 VETEROK", action = "管理")
                    Spacer(Modifier.height(12.dp))
                    AppBadge()
                    Spacer(Modifier.height(24.dp))
                }
                BottomBar(selectedTab = selectedTab, onSelected = { selectedTab = it })
            }
        }
    }
}

@Composable
private fun Header() {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.weight(1f)) {
            Text("VETEROK", color = Teal, fontSize = 14.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Text("轻轻生活，慢慢发光", color = Ink, fontSize = 13.sp)
        }
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(CircleShape)
                .background(Color(0xFFE4B47B)),
            contentAlignment = Alignment.Center
        ) {
            Text("林", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun Greeting() {
    Text("早上好，朋友", color = MutedInk, fontSize = 14.sp)
    Spacer(Modifier.height(4.dp))
    Text("给今天留一点风", color = Ink, fontSize = 30.sp, fontWeight = FontWeight.Bold)
}

@Composable
private fun DailyBreath(checkedIn: Boolean, onCheckIn: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Teal)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(listOf(Color(0xFF28665E), Color(0xFF4F9381)))
                )
                .padding(22.dp)
        ) {
            Column {
                Text("DAILY BREATH", color = Color(0xFFB9DED1), fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.8.sp)
                Spacer(Modifier.height(8.dp))
                Text("今天也可以只做好一件小事。", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(7.dp))
                Text("记录当下的心情，让微风替你收藏。", color = Color(0xFFD9EEE6), fontSize = 13.sp)
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = onCheckIn,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Teal)
                ) {
                    Text(if (checkedIn) "已完成今日记录 ✓" else "记录此刻", fontWeight = FontWeight.Bold)
                }
            }
            Text("✦", modifier = Modifier.align(Alignment.TopEnd), color = Color(0xFFB9DED1), fontSize = 40.sp)
        }
    }
}

private data class Inspiration(val title: String, val subtitle: String, val color: Color)

@Composable
private fun InspirationRow() {
    val items = listOf(
        Inspiration("窗边的十分钟", "给自己一段留白", Color(0xFFE5D5BD)),
        Inspiration("散步去看海", "把心交给远方", Color(0xFFC9E1DF)),
        Inspiration("一杯热茶", "慢下来就很好", Color(0xFFF0D0C0))
    )
    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        items(items) { item ->
            Card(
                modifier = Modifier.width(168.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = item.color)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("✺", color = Color.White.copy(alpha = 0.85f), fontSize = 26.sp)
                    Spacer(Modifier.height(24.dp))
                    Text(item.title, color = Ink, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(Modifier.height(4.dp))
                    Text(item.subtitle, color = Ink.copy(alpha = 0.65f), fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(title: String, action: String) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(title, color = Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        Text(action, color = Teal, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun AppBadge() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = R.drawable.googleplay),
                contentDescription = "Google Play",
                modifier = Modifier
                    .size(width = 104.dp, height = 70.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("VETEROK 伴手礼", color = Ink, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(Modifier.height(3.dp))
                Text("把今天的好心情保存下来", color = MutedInk, fontSize = 12.sp)
            }
            Icon(Icons.Outlined.BookmarkBorder, contentDescription = "收藏", tint = Teal)
        }
    }
}

@Composable
private fun BottomBar(selectedTab: Int, onSelected: (Int) -> Unit) {
    val tabs = listOf(
        Pair("首页", Icons.Outlined.Home),
        Pair("发现", Icons.Outlined.Explore),
        Pair("收藏", Icons.Outlined.BookmarkBorder),
        Pair("我的", Icons.Outlined.PersonOutline)
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .navigationBarsPadding()
            .padding(top = 10.dp, bottom = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        tabs.forEachIndexed { index, tab ->
            val tint = if (selectedTab == index) Teal else MutedInk.copy(alpha = 0.65f)
            Column(
                modifier = Modifier
                    .clickable { onSelected(index) }
                    .padding(horizontal = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(tab.second, contentDescription = tab.first, tint = tint, modifier = Modifier.size(22.dp))
                Spacer(Modifier.height(3.dp))
                Text(tab.first, color = tint, fontSize = 11.sp, textAlign = TextAlign.Center)
            }
        }
    }
}
