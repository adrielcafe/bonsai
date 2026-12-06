package cafe.adriel.bonsai.core.tree

import androidx.compose.runtime.AbstractApplier
import androidx.compose.runtime.Composition
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.Recomposer
import cafe.adriel.bonsai.core.node.Leaf
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

public class TreeTest {
    @Test
    public fun disposingParentDisposesTreeComposition() {
        val recomposer = Recomposer(EmptyCoroutineContext)
        val composition = Composition(NoOpApplier(), recomposer)
        var childDisposed = false
        lateinit var tree: Tree<String>
        try {
            composition.setContent {
                tree = Tree {
                    Leaf("retained")
                    DisposableEffect(Unit) { onDispose { childDisposed = true } }
                }
            }
            assertEquals(1, tree.nodes.size)
            assertFalse(childDisposed)

            composition.dispose()

            assertTrue(childDisposed)
            assertTrue(tree.nodes.isEmpty())
        } finally {
            composition.dispose()
            recomposer.close()
        }
    }

    private class NoOpApplier : AbstractApplier<Unit>(Unit) {
        override fun insertTopDown(index: Int, instance: Unit) = Unit
        override fun insertBottomUp(index: Int, instance: Unit) = Unit
        override fun remove(index: Int, count: Int) = Unit
        override fun move(from: Int, to: Int, count: Int) = Unit
        override fun onClear() = Unit
    }
}
