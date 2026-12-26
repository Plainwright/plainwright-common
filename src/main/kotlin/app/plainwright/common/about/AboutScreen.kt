package app.plainwright.common.about

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import app.plainwright.common.PLAINWRIGHT_APPS
import app.plainwright.common.PLAINWRIGHT_SITE
import app.plainwright.common.R

/**
 * The About Plainwright screen every app shows: this app's version, the family promise,
 * where to get a newer one, the licence and the other apps with their downloads. Links open in the browser; the app itself never goes online.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutPlainwrightScreen(
    appName: String,
    versionName: String,
    repo: String,
    onBack: () -> Unit,
) {
    val uri = LocalUriHandler.current
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.pw_about_title)) },
                navigationIcon = { TextButton(onClick = onBack) { Text(stringResource(R.string.pw_back)) } },
            )
        },
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            item {
                Text(appName, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
                Text(stringResource(R.string.pw_version, versionName), style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(8.dp))
                OutlinedButton(onClick = { uri.openUri("$PLAINWRIGHT_SITE/$repo") }) {
                    Text(stringResource(R.string.pw_check_version))
                }
                Text(
                    stringResource(R.string.pw_check_version_how),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(16.dp))
                Text(stringResource(R.string.pw_promise), style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(8.dp))
                Text(stringResource(R.string.pw_licence), style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TextButton(onClick = { uri.openUri("https://github.com/Plainwright/$repo") }) {
                        Text(stringResource(R.string.pw_source_code))
                    }
                    TextButton(onClick = { uri.openUri(PLAINWRIGHT_SITE) }) {
                        Text(stringResource(R.string.pw_website))
                    }
                }
                Spacer(Modifier.height(16.dp))
                HorizontalDivider()
                Spacer(Modifier.height(12.dp))
                Text(stringResource(R.string.pw_family), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
            }
            items(PLAINWRIGHT_APPS, key = { it.packageId }) { app ->
                Row(
                    modifier = Modifier.padding(vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(Modifier.size(28.dp).background(app.color, RoundedCornerShape(8.dp)))
                    Column(Modifier.weight(1f).padding(horizontal = 14.dp)) {
                        Text(app.name, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                        Text(app.what, style = MaterialTheme.typography.bodyMedium)
                    }
                    if (app.released && app.repo != repo) {
                        val label = stringResource(R.string.pw_download_app, app.name)
                        TextButton(onClick = { uri.openUri(app.page) }) {
                            Text(stringResource(R.string.pw_download), Modifier.semantics { contentDescription = label })
                        }
                    } else {
                        // As far in as the word on the buttons, so the column lines up.
                        Text(
                            stringResource(if (app.repo == repo) R.string.pw_this_app else R.string.pw_planned),
                            modifier = Modifier.padding(horizontal = 12.dp),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}
