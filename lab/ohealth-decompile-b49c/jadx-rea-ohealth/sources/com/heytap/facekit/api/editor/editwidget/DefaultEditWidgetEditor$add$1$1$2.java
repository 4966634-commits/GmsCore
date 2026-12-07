package com.heytap.facekit.api.editor.editwidget;

import com.oplus.aiunit.vision.xs6;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.JsonArray;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
final class DefaultEditWidgetEditor$add$1$1$2 extends Lambda implements Function0<Integer> {
    final /* synthetic */ Ref.ObjectRef<xs6> $appendedTo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultEditWidgetEditor$add$1$1$2(Ref.ObjectRef<xs6> objectRef) {
        super(0);
        this.$appendedTo = objectRef;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final Integer invoke() {
        JsonArray group;
        xs6 xs6Var = this.$appendedTo.element;
        return Integer.valueOf(((xs6Var == null || (group = xs6Var.getGroup()) == null) ? 0 : group.size()) - 1);
    }
}
