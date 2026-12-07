package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¨\u0006\u0003"}, d2 = {"withDefaultsFrom", "Landroidx/compose/foundation/text/KeyboardOptions;", "defaults", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TextFieldDecoratorModifierKt {
    @NotNull
    public static final KeyboardOptions withDefaultsFrom(@NotNull KeyboardOptions keyboardOptions, @Nullable KeyboardOptions keyboardOptions2) {
        if (keyboardOptions2 == null) {
            return keyboardOptions;
        }
        return new KeyboardOptions(!KeyboardCapitalization.m4067equalsimpl0(keyboardOptions.getCapitalization(), KeyboardCapitalization.INSTANCE.m4076getNoneIUNYP9k()) ? keyboardOptions.getCapitalization() : keyboardOptions2.getCapitalization(), keyboardOptions.getAutoCorrect() && keyboardOptions2.getAutoCorrect(), !KeyboardType.m4082equalsimpl0(keyboardOptions.getKeyboardType(), KeyboardType.INSTANCE.m4102getTextPjHm6EE()) ? keyboardOptions.getKeyboardType() : keyboardOptions2.getKeyboardType(), !ImeAction.m4035equalsimpl0(keyboardOptions.getImeAction(), ImeAction.INSTANCE.m4047getDefaulteUduSuo()) ? keyboardOptions.getImeAction() : keyboardOptions2.getImeAction(), null, 16, null);
    }
}
