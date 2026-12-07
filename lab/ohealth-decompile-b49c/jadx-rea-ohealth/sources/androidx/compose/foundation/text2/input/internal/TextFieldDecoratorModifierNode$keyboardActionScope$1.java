package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.input.ImeAction;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, d2 = {"androidx/compose/foundation/text2/input/internal/TextFieldDecoratorModifierNode$keyboardActionScope$1", "Landroidx/compose/foundation/text/KeyboardActionScope;", "focusManager", "Landroidx/compose/ui/focus/FocusManager;", "getFocusManager", "()Landroidx/compose/ui/focus/FocusManager;", "defaultKeyboardAction", "", "imeAction", "Landroidx/compose/ui/text/input/ImeAction;", "defaultKeyboardAction-KlQnJC8", "(I)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class TextFieldDecoratorModifierNode$keyboardActionScope$1 implements KeyboardActionScope {
    final /* synthetic */ TextFieldDecoratorModifierNode this$0;

    public TextFieldDecoratorModifierNode$keyboardActionScope$1(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode) {
        this.this$0 = textFieldDecoratorModifierNode;
    }

    private final FocusManager getFocusManager() {
        return (FocusManager) CompositionLocalConsumerModifierNodeKt.currentValueOf(this.this$0, CompositionLocalsKt.getLocalFocusManager());
    }

    @Override // androidx.compose.foundation.text.KeyboardActionScope
    /* renamed from: defaultKeyboardAction-KlQnJC8 */
    public void mo852defaultKeyboardActionKlQnJC8(int imeAction) {
        ImeAction.Companion companion = ImeAction.INSTANCE;
        if (ImeAction.m4035equalsimpl0(imeAction, companion.m4050getNexteUduSuo())) {
            getFocusManager().mo1752moveFocus3ESFkO8(FocusDirection.INSTANCE.m1748getNextdhqQ8s());
            return;
        }
        if (ImeAction.m4035equalsimpl0(imeAction, companion.m4052getPreviouseUduSuo())) {
            getFocusManager().mo1752moveFocus3ESFkO8(FocusDirection.INSTANCE.m1749getPreviousdhqQ8s());
        } else {
            if (ImeAction.m4035equalsimpl0(imeAction, companion.m4048getDoneeUduSuo())) {
                this.this$0.requireKeyboardController().hide();
                return;
            }
            if (ImeAction.m4035equalsimpl0(imeAction, companion.m4049getGoeUduSuo()) ? true : ImeAction.m4035equalsimpl0(imeAction, companion.m4053getSearcheUduSuo()) ? true : ImeAction.m4035equalsimpl0(imeAction, companion.m4054getSendeUduSuo()) ? true : ImeAction.m4035equalsimpl0(imeAction, companion.m4047getDefaulteUduSuo())) {
                return;
            }
            ImeAction.m4035equalsimpl0(imeAction, companion.m4051getNoneeUduSuo());
        }
    }
}
