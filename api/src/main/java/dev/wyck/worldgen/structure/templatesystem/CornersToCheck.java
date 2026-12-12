package dev.wyck.worldgen.structure.templatesystem;

import dev.wyck.annotations.AsOf;
import dev.wyck.wrapper.KeyedEnumTranslator;
import dev.wyck.wrapper.WrappedEnumerator;
import org.jspecify.annotations.NullMarked;

/**
 * Selects which corners of a piece's bounding box a density predicate samples.
 * @since 4.0.0
 * @author Jsinco
 */
@NullMarked
@AsOf("4.0.0")
public enum CornersToCheck implements WrappedEnumerator<CornersToCheck> {
    TOP,
    BOTTOM,
    ALL;

    public static final KeyedEnumTranslator<CornersToCheck> TRANSLATOR = KeyedEnumTranslator.byName(CornersToCheck.class);

    @Override
    public KeyedEnumTranslator<CornersToCheck> translator() {
        return TRANSLATOR;
    }
}
