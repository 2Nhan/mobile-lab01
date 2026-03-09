package com.example.myfirstapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myfirstapplication.ui.theme.MyFirstApplicationTheme

@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Header Section
        item {
            HeaderSection()
        }

        // Contact Info
        item {
            ContactInfoSection()
        }

        // About Me Section
        item {
            CvSection(title = "Giới thiệu bản thân") {
                Text(
                    text = "Tôi là một lập trình viên Android đam mê tạo ra các ứng dụng di động mượt mà và thân thiện với người dùng. Tôi luôn tìm tòi những công nghệ mới như Jetpack Compose.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        // Experience Section
        item {
            CvSection(title = "Kinh nghiệm làm việc") {
                ExperienceItem(
                    role = "Android Developer",
                    company = "Công ty Công nghệ ABC",
                    period = "2022 - Hiện tại",
                    description = "Phát triển các tính năng mới cho ứng dụng thương mại điện tử, tối ưu hóa hiệu năng và triển khai CI/CD."
                )
                Spacer(modifier = Modifier.height(12.dp))
                ExperienceItem(
                    role = "Intern Developer",
                    company = "Startup XYZ",
                    period = "2021 - 2022",
                    description = "Hỗ trợ bảo trì code base cũ và viết Unit Test."
                )
            }
        }

        // Education Section
        item {
            CvSection(title = "Học vấn") {
                ExperienceItem(
                    role = "Cử nhân Công nghệ thông tin",
                    company = "Đại học Công Nghệ Thông Tin - ĐHQGTPHCM",
                    period = "2017 - 2021",
                    description = "GPA: 3.0/4.0. Chuyên ngành Hệ thống thông tin."
                )
            }
        }

        // Skills Section
        item {
            CvSection(title = "Kỹ năng") {
                MyFlowRow(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SkillTag("Kotlin")
                    SkillTag("Jetpack Compose")
                    SkillTag("Android SDK")
                    SkillTag("MVVM")
                    SkillTag("Git")
                    SkillTag("Firebase")
                }
            }
        }
    }
}

@Composable
fun HeaderSection() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Avatar
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                modifier = Modifier.size(80.dp),
                tint = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Lê Tự Nhân",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Android Developer",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.secondary
        )
    }
}

@Composable
fun ContactInfoSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            ContactItem(icon = Icons.Default.Email, text = "23521076@gm.uit.edu.vn")
            ContactItem(icon = Icons.Default.Phone, text = "090 123 4567")
            ContactItem(icon = Icons.Default.LocationOn, text = "Hồ Chí Minh, Việt Nam")
        }
    }
}

@Composable
fun ContactItem(icon: ImageVector, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = text, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun CvSection(title: String, content: @Composable () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = title.uppercase(),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 8.dp),
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outlineVariant
        )
        content()
    }
}

@Composable
fun ExperienceItem(role: String, company: String, period: String, description: String) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = role, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            Text(text = period, style = MaterialTheme.typography.labelMedium)
        }
        Text(text = company, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = description, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun SkillTag(skill: String) {
    Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
    ) {
        Text(
            text = skill,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MyFlowRow(
    modifier: Modifier = Modifier,
    content: @Composable FlowRowScope.() -> Unit
) {
    androidx.compose.foundation.layout.FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        content = content
    )
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    MyFirstApplicationTheme {
        ProfileScreen()
    }
}
