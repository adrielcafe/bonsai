package cafe.adriel.bonsai.sample.tree

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cafe.adriel.bonsai.core.Bonsai
import cafe.adriel.bonsai.core.tree.Tree
import cafe.adriel.bonsai.json.JsonBonsaiStyle
import cafe.adriel.bonsai.json.JsonTree
import io.github.vooft.sample.generated.resources.Res
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.JsonElement
import org.jetbrains.compose.resources.ExperimentalResourceApi

@OptIn(ExperimentalResourceApi::class)
object JsonTreeScreen : TreeScreen<JsonElement> {

    override val title = "JSON Tree"

    @Composable
    override fun composeTree(): Tree<JsonElement> {
        val json = runBlocking { Res.readBytes("files/response.json").decodeToString() }
        return JsonTree(json)
    }

    @Composable
    override fun BonsaiContent(tree: Tree<JsonElement>, modifier: Modifier) {
        Bonsai(
            tree = tree,
            style = JsonBonsaiStyle(),
            modifier = modifier
        )
    }
}
