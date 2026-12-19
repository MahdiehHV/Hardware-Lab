package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.content.CurriculumContent
import com.example.ui.screens.AchievementsCertificatesScreen
import com.example.ui.screens.GamesScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.Lab3DScreen
import com.example.ui.screens.LessonDetailScreen
import com.example.ui.screens.LessonsListScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuizzesScreen
import com.example.ui.screens.ReferenceHubScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.TeacherPanelScreen
import com.example.ui.screens.TroubleshootingScreen
import com.example.ui.screens.VirtualAssemblyScreen
import com.example.ui.theme.DeepBlack
import com.example.ui.theme.HardwareLabTheme
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.NeonPurpleDim
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.utils.PdfGenerator
import java.io.File

private data class TopNavItem(val route: String, val label: String, val icon: ImageVector)

@Composable
fun HardwareLabApp(vm: HardwareLabViewModel = viewModel()) {
    val prefs by vm.preferences.collectAsStateWithLifecycle()
    val allProfiles by vm.allProfiles.collectAsStateWithLifecycle()
    val activeProfile by vm.activeProfile.collectAsStateWithLifecycle()
    val lessonProgress by vm.lessonProgress.collectAsStateWithLifecycle()
    val quizAttempts by vm.quizAttempts.collectAsStateWithLifecycle()
    val descriptiveAnswers by vm.descriptiveAnswers.collectAsStateWithLifecycle()
    val activityLogs by vm.activityLogs.collectAsStateWithLifecycle()
    val earnedAchievements by vm.earnedAchievements.collectAsStateWithLifecycle()
    val certificates by vm.certificates.collectAsStateWithLifecycle()
    val myAssignments by vm.myAssignments.collectAsStateWithLifecycle()
    val allAssignments by vm.allAssignments.collectAsStateWithLifecycle()
    val allQuizAttempts by vm.allQuizAttempts.collectAsStateWithLifecycle()
    val allDescriptiveAnswers by vm.allDescriptiveAnswers.collectAsStateWithLifecycle()
    val customQuestionEntities by vm.customQuestionEntities.collectAsStateWithLifecycle()
    val customQuizQuestions by vm.customQuizQuestions.collectAsStateWithLifecycle()
    val isTeacherUnlocked by vm.isTeacherUnlocked.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current
    var readyPdf by remember { mutableStateOf<Pair<File, String>?>(null) }

    LaunchedEffect(Unit) {
        vm.events.collect { event ->
            when (event) {
                is AppUiEvent.ToastMessage -> snackbarHostState.showSnackbar(event.text)
                is AppUiEvent.PdfReady -> readyPdf = event.file to event.title
            }
        }
    }

    val topNavItems = remember {
        listOf(
            TopNavItem("home", "خانه", Icons.Default.Home),
            TopNavItem("lessons", "آموزش", Icons.AutoMirrored.Filled.MenuBook),
            TopNavItem("lab3d", "۳ بعدی", Icons.Default.ViewInAr),
            TopNavItem("assembly", "مونتاژ", Icons.Default.Build),
            TopNavItem("quizzes", "آزمون", Icons.Default.Quiz)
        )
    }

    HardwareLabTheme(
        fontScale = prefs.fontScale,
        glowEnabled = prefs.glowEffectsEnabled
    ) {
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry?.destination?.route ?: "home"
        val showPrimaryNav = currentRoute in topNavItems.map { it.route }

        fun navigateTopLevel(route: String) {
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(DeepBlack)
        ) {
            val useRail = maxWidth >= 600.dp

            Scaffold(
                containerColor = DeepBlack,
                contentWindowInsets = WindowInsets.safeDrawing,
                snackbarHost = { SnackbarHost(snackbarHostState) },
                bottomBar = {
                    if (showPrimaryNav && !useRail) {
                        NavigationBar(
                            containerColor = ObsidianSurface,
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            topNavItems.forEach { item ->
                                val selected = currentRoute == item.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(item.route) },
                                    icon = { Icon(item.icon, contentDescription = item.label) },
                                    label = { Text(item.label, style = MaterialTheme.typography.labelSmall) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = NeonPurple,
                                        selectedTextColor = NeonPurple,
                                        indicatorColor = NeonPurpleDim,
                                        unselectedIconColor = TextSecondary,
                                        unselectedTextColor = TextSecondary
                                    )
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (showPrimaryNav && useRail) {
                        NavigationRail(
                            containerColor = ObsidianSurface,
                            modifier = Modifier
                                .fillMaxHeight()
                                .windowInsetsPadding(WindowInsets.navigationBars)
                        ) {
                            topNavItems.forEach { item ->
                                val selected = currentRoute == item.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(item.route) },
                                    icon = { Icon(item.icon, contentDescription = item.label) },
                                    label = { Text(item.label, style = MaterialTheme.typography.labelSmall) },
                                    colors = NavigationRailItemDefaults.colors(
                                        selectedIconColor = NeonPurple,
                                        selectedTextColor = NeonPurple,
                                        indicatorColor = NeonPurpleDim,
                                        unselectedIconColor = TextSecondary,
                                        unselectedTextColor = TextSecondary
                                    )
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                        NavHost(navController = navController, startDestination = "home") {
                            composable("home") {
                                HomeDashboardScreen(
                                    profile = activeProfile,
                                    lessonProgress = lessonProgress,
                                    quizAttempts = quizAttempts,
                                    assignments = myAssignments,
                                    earnedAchievementsCount = earnedAchievements.size,
                                    onNavigate = { route ->
                                        if (route in topNavItems.map { it.route }) navigateTopLevel(route)
                                        else navController.navigate(route)
                                    },
                                    onToggleAssignment = { id, done -> vm.toggleAssignmentCompleted(id, done) }
                                )
                            }

                            composable("lessons") {
                                LessonsListScreen(
                                    lessonProgress = lessonProgress,
                                    onBack = { navController.popBackStack() },
                                    onOpenLesson = { id -> navController.navigate("lesson/$id") }
                                )
                            }

                            composable(
                                route = "lesson/{lessonId}",
                                arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                            ) { entry ->
                                val id = entry.arguments?.getString("lessonId") ?: "mb_form_factor"
                                val lesson = CurriculumContent.getLessonById(id) ?: CurriculumContent.lessons.first()
                                val done = lessonProgress.any { it.lessonId == lesson.id && it.completed }
                                LessonDetailScreen(
                                    lesson = lesson,
                                    isCompleted = done,
                                    onBack = { navController.popBackStack() },
                                    onMarkComplete = { exOk -> vm.markLessonCompleted(lesson.id, exOk) }
                                )
                            }

                            composable("lab3d") {
                                Lab3DScreen(
                                    onBack = { navController.popBackStack() },
                                    onOpenLesson = { id -> navController.navigate("lesson/$id") }
                                )
                            }

                            composable("assembly") {
                                VirtualAssemblyScreen(
                                    onBack = { navController.popBackStack() },
                                    onAssemblySuccess = { summary -> vm.recordAssemblySuccess(summary) }
                                )
                            }

                            composable("troubleshooting") {
                                val persistedSolved = remember(activityLogs) {
                                    activityLogs
                                        .filter { it.type == "troubleshoot" }
                                        .map { it.title.removePrefix("عیب‌یابی موفق: ").trim() }
                                        .toSet()
                                }
                                TroubleshootingScreen(
                                    persistedSolvedTitles = persistedSolved,
                                    onBack = { navController.popBackStack() },
                                    onScenarioSolved = { title -> vm.recordTroubleshootingSolved(title) }
                                )
                            }

                            composable("games") {
                                GamesScreen(
                                    onBack = { navController.popBackStack() },
                                    onOpenAssemblyGame = { navController.navigate("assembly") },
                                    onGameWon = { name, xp -> vm.recordGameWon(name, xp) }
                                )
                            }

                            composable("quizzes") {
                                QuizzesScreen(
                                    customQuestions = customQuizQuestions,
                                    quizAttempts = quizAttempts,
                                    descriptiveAnswers = descriptiveAnswers,
                                    onBack = { navController.popBackStack() },
                                    onQuizFinished = { title, cat, diff, type, score, total, dur ->
                                        vm.recordQuizAttempt(title, cat, diff, type, score, total, dur)
                                    },
                                    onSaveDescriptive = { q, ans -> vm.saveDescriptiveAnswer(q, ans) }
                                )
                            }

                            composable("glossary") {
                                ReferenceHubScreen(
                                    initialTab = 0,
                                    onBack = { navController.popBackStack() },
                                    onOpenLesson = { id -> navController.navigate("lesson/$id") }
                                )
                            }

                            composable("qa") {
                                ReferenceHubScreen(
                                    initialTab = 1,
                                    onBack = { navController.popBackStack() },
                                    onOpenLesson = { id -> navController.navigate("lesson/$id") }
                                )
                            }

                            composable("media") {
                                ReferenceHubScreen(
                                    initialTab = 2,
                                    onBack = { navController.popBackStack() },
                                    onOpenLesson = { id -> navController.navigate("lesson/$id") }
                                )
                            }

                            composable("progress") {
                                ProgressScreen(
                                    profile = activeProfile,
                                    allProfiles = allProfiles,
                                    lessonProgress = lessonProgress,
                                    quizAttempts = quizAttempts,
                                    activityLogs = activityLogs,
                                    earnedAchievementsCount = earnedAchievements.size,
                                    onBack = { navController.popBackStack() },
                                    onExportReportPdf = { vm.exportReportCard() },
                                    onOpenLesson = { id -> navController.navigate("lesson/$id") }
                                )
                            }

                            composable("achievements") {
                                AchievementsCertificatesScreen(
                                    profile = activeProfile,
                                    lessonProgress = lessonProgress,
                                    earnedAchievements = earnedAchievements,
                                    certificates = certificates,
                                    onBack = { navController.popBackStack() },
                                    onIssueCertificate = { title, desc -> vm.issueCertificate(title, desc) }
                                )
                            }

                            composable("teacher") {
                                TeacherPanelScreen(
                                    isUnlocked = isTeacherUnlocked,
                                    allProfiles = allProfiles,
                                    allQuizAttempts = allQuizAttempts,
                                    allDescriptiveAnswers = allDescriptiveAnswers,
                                    allAssignments = allAssignments,
                                    customQuestions = customQuestionEntities,
                                    onBack = { navController.popBackStack() },
                                    onUnlock = { pin -> vm.unlockTeacherPanel(pin) },
                                    onLock = { vm.lockTeacherPanel() },
                                    onCreateStudent = { name, group -> vm.createProfile(name, group, switchToIt = false) },
                                    onExportStudentReport = { id -> vm.exportReportCard(id) },
                                    onGradeDescriptive = { id, s, note -> vm.gradeDescriptiveAnswer(id, s, note) },
                                    onAddAssignment = { pid, title, route, note -> vm.addTeacherAssignment(pid, title, route, note) },
                                    onDeleteAssignment = { id -> vm.deleteAssignment(id) },
                                    onAddCustomQuestion = { cat, diff, q, a, b, c, d, idx, exp ->
                                        vm.addCustomQuestion(cat, diff, q, a, b, c, d, idx, exp)
                                    },
                                    onDeleteCustomQuestion = { id -> vm.deleteCustomQuestion(id) }
                                )
                            }

                            composable("settings") {
                                SettingsScreen(
                                    preferences = prefs,
                                    activeProfile = activeProfile,
                                    allProfiles = allProfiles,
                                    onBack = { navController.popBackStack() },
                                    onSwitchProfile = { id -> vm.switchProfile(id) },
                                    onCreateProfile = { name, group -> vm.createProfile(name, group, switchToIt = true) },
                                    onDeleteProfile = { id -> vm.deleteProfile(id) },
                                    onUpdateFontScale = { vm.updateFontScale(it) },
                                    onUpdateGlow = { vm.updateGlowEffects(it) },
                                    onUpdateHaptics = { vm.updateHapticsEnabled(it) },
                                    onUpdateDailyGoal = { vm.updateDailyGoal(it) },
                                    onChangeTeacherPin = { oldP, newP -> vm.changeTeacherPin(oldP, newP) },
                                    onResetProgress = { vm.resetActiveProfileProgress() }
                                )
                            }
                        }
                    }
                }
            }

            // PDF Exported Confirmation Dialog
            readyPdf?.let { (file, title) ->
                AlertDialog(
                    onDismissRequest = { readyPdf = null },
                    title = { Text("فایل PDF آماده است", color = TextPrimary) },
                    text = {
                        Text(
                            "«$title» با موفقیت به‌صورت آفلاین در حافظه داخلی اپلیکیشن ذخیره شد:\n${file.name}",
                            color = TextSecondary
                        )
                    },
                    confirmButton = {
                        TextButton(onClick = {
                            readyPdf = null
                            if (!PdfGenerator.openPdfExternally(context, file)) {
                                android.widget.Toast.makeText(
                                    context,
                                    "اپلیکیشن نمایش PDF روی دستگاه یافت نشد. فایل به‌صورت آفلاین در حافظه داخلی ذخیره شده است.",
                                    android.widget.Toast.LENGTH_LONG
                                ).show()
                            }
                        }) {
                            Text("باز کردن / چاپ PDF", color = NeonPurple)
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { readyPdf = null }) {
                            Text("بستن", color = TextSecondary)
                        }
                    }
                )
            }
        }
    }
}
