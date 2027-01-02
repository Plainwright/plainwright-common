package app.plainwright.common.about

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import app.plainwright.common.PLAINWRIGHT_APPS
import app.plainwright.common.PLAINWRIGHT_SITE
import app.plainwright.common.PlainwrightApp
import app.plainwright.common.R

/**
 * The About screen every app shows: this app and its version, what Plainwright promises, where to find more, and the other apps, with
 * Open for the ones on this phone and Get for the rest. Links open in the browser or the mail app; the app itself never goes online.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutPlainwrightScreen(
    appName: String,
    versionName: String,
    repo: String,
    onBack: () -> Unit,
) {
    val context = LocalContext.current
    val here = PLAINWRIGHT_APPS.firstOrNull { it.repo == repo }
    // Looked up again on coming back, such as from installing one.
    val inFront = LocalWindowInfo.current.isWindowFocused
    val installed = remember(inFront) { PLAINWRIGHT_APPS.filter { context.packageManager.getLaunchIntentForPackage(it.packageId) != null }.map { it.repo }.toSet() }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.pw_about_title), fontWeight = FontWeight.Bold) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(painterResource(R.drawable.pw_back), contentDescription = stringResource(R.string.pw_back)) } },
            )
        },
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier.widthIn(max = 640.dp).fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                item(key = "app") { ThisApp(appName, versionName, here) { context.show("$PLAINWRIGHT_SITE/$repo") } }
                item(key = "links") {
                    Surface(shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                        Column {
                            LinkRow(stringResource(R.string.pw_whats_new)) { context.show("https://github.com/Plainwright/$repo/releases") }
                            HorizontalDivider(Modifier.padding(start = 20.dp))
                            // The version goes along in the subject: it is the first thing anyone would have to ask.
                            LinkRow(stringResource(R.string.pw_report)) { context.show("mailto:hello@plainwright.app?subject=" + android.net.Uri.encode("$appName $versionName")) }
                            HorizontalDivider(Modifier.padding(start = 20.dp))
                            LinkRow(stringResource(R.string.pw_source_code)) { context.show("https://github.com/Plainwright/$repo") }
                            HorizontalDivider(Modifier.padding(start = 20.dp))
                            LinkRow(stringResource(R.string.pw_website)) { context.show(PLAINWRIGHT_SITE) }
                        }
                    }
                }
                item(key = "more") { Head(stringResource(R.string.pw_family)) }
                items(PLAINWRIGHT_APPS.filter { it.released && it.repo != repo }, key = { it.repo }) { app ->
                    OtherApp(
                        app, has = app.repo in installed,
                        onOpen = { context.packageManager.getLaunchIntentForPackage(app.packageId)?.let { context.start(it) } },
                        onGet = { context.show(app.page) },
                    )
                }
                val later = PLAINWRIGHT_APPS.filter { !it.released }
                if (later.isNotEmpty()) {
                    item(key = "h-later") { Head(stringResource(R.string.pw_planned)) }
                    item(key = "later") {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            later.forEach { app ->
                                Column(Modifier.weight(1f).semantics(mergeDescendants = true) { }, horizontalAlignment = Alignment.CenterHorizontally) {
                                    AppIcon(app, 48.dp, Modifier.alpha(0.55f))
                                    Text(app.name, Modifier.padding(top = 6.dp), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                }
                            }
                        }
                    }
                }
                item(key = "licence") {
                    Text(
                        stringResource(R.string.pw_licence),
                        Modifier.fillMaxWidth().padding(top = 20.dp),
                        style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center,
                    )
                }
            }
        }
    }
}

/** The app you are in: its icon, its version, the way to a newer one, and the promise it keeps. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ThisApp(name: String, version: String, app: PlainwrightApp?, onCheck: () -> Unit) {
    Surface(shape = RoundedCornerShape(28.dp), color = MaterialTheme.colorScheme.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(horizontal = 20.dp, vertical = 24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            if (app != null) AppIcon(app, 88.dp)
            Text(name, Modifier.padding(top = 14.dp).semantics { heading() }, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold, textAlign = TextAlign.Center)
            Text(stringResource(R.string.pw_version, version), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Button(onClick = onCheck, Modifier.padding(top = 14.dp)) { Text(stringResource(R.string.pw_check_version), fontWeight = FontWeight.Bold) }
            Text(
                stringResource(R.string.pw_check_version_how),
                Modifier.padding(top = 4.dp),
                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center,
            )
            FlowRow(
                Modifier.padding(top = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally), verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                listOf(R.string.pw_no_ads, R.string.pw_no_account, R.string.pw_no_paywall, R.string.pw_offline).forEach { Promise(stringResource(it)) }
            }
        }
    }
}

@Composable
private fun Promise(text: String) {
    Row(
        Modifier.background(MaterialTheme.colorScheme.secondaryContainer, RoundedCornerShape(50)).padding(start = 8.dp, end = 12.dp, top = 6.dp, bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(painterResource(R.drawable.pw_check), contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.onSecondaryContainer)
        Text(text, Modifier.padding(start = 5.dp), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSecondaryContainer)
    }
}

/** An app's icon as it is on the home screen: white on its own colour. */
@Composable
private fun AppIcon(app: PlainwrightApp, size: Dp, modifier: Modifier = Modifier) {
    Box(modifier.size(size).background(app.color, RoundedCornerShape(size * 0.25f)), contentAlignment = Alignment.Center) {
        Icon(painterResource(app.glyph), contentDescription = null, modifier = Modifier.size(size), tint = Color.White)
    }
}

@Composable
private fun Head(text: String) = Text(
    text, Modifier.padding(start = 4.dp, top = 20.dp, bottom = 4.dp).semantics { heading() },
    style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold,
)

@Composable
private fun LinkRow(text: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clickable(role = Role.Button, onClick = onClick).heightIn(min = 54.dp).padding(start = 20.dp, end = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text, Modifier.weight(1f).padding(vertical = 12.dp), style = MaterialTheme.typography.bodyLarge)
        Icon(painterResource(R.drawable.pw_out), contentDescription = null, modifier = Modifier.size(20.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun OtherApp(app: PlainwrightApp, has: Boolean, onOpen: () -> Unit, onGet: () -> Unit) {
    Surface(shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(horizontal = 14.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            AppIcon(app, 48.dp)
            Column(Modifier.weight(1f).padding(horizontal = 14.dp)) {
                Text(app.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(app.what, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            // The name goes with it for TalkBack, or there would be a row of the same words.
            val label = stringResource(if (has) R.string.pw_open_app else R.string.pw_download_app, app.name)
            val named = Modifier.semantics { contentDescription = label }
            if (has) OutlinedButton(onClick = onOpen) { Text(stringResource(R.string.pw_open), named) }
            else FilledTonalButton(onClick = onGet) { Text(stringResource(R.string.pw_download), named, fontWeight = FontWeight.Bold) }
        }
    }
}

private fun Context.show(address: String) = start(Intent(Intent.ACTION_VIEW, address.toUri()))

/** Starts it, or shows the address when the phone has nothing that opens it. */
private fun Context.start(intent: Intent) {
    try {
        startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(this, intent.dataString?.substringBefore('?')?.removePrefix("mailto:").orEmpty(), Toast.LENGTH_LONG).show()
    }
}
