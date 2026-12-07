package com.heytap.facekit.api.editor.editwidget;

import com.heytap.facekit.converter.type.ManifestWidgetType;
import com.oplus.aiunit.vision.ssl;
import com.oplus.aiunit.vision.xs6;
import com.oplus.aiunit.vision.ysh;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonObject;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultEditWidgetEditor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultEditWidgetEditor.kt\ncom/heytap/facekit/api/editor/editwidget/DefaultEditWidgetEditor$add$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,242:1\n800#2,11:243\n*S KotlinDebug\n*F\n+ 1 DefaultEditWidgetEditor.kt\ncom/heytap/facekit/api/editor/editwidget/DefaultEditWidgetEditor$add$1$1$1\n*L\n47#1:243,11\n*E\n"})
/* loaded from: classes8.dex */
final class DefaultEditWidgetEditor$add$1$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Ref.ObjectRef<xs6> $appendedTo;
    final /* synthetic */ ssl $group;
    final /* synthetic */ JsonObject $item;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultEditWidgetEditor$add$1$1$1(ssl sslVar, JsonObject jsonObject, Ref.ObjectRef<xs6> objectRef) {
        super(0);
        this.$group = sslVar;
        this.$item = jsonObject;
        this.$appendedTo = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, com.oplus.aiunit.vision.xs6] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        List<ysh> listA = this.$group.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (obj instanceof xs6) {
                arrayList.add(obj);
            }
        }
        xs6 xs6Var = (xs6) CollectionsKt.firstOrNull((List) arrayList);
        ?? r02 = xs6Var;
        if (xs6Var == null) {
            xs6 xs6Var2 = new xs6();
            ssl sslVar = this.$group;
            xs6Var2.p(ManifestWidgetType.EDIT_WIDGET.getJsonKey());
            sslVar.a().add(xs6Var2);
            r02 = xs6Var2;
        }
        r02.w(new JsonArray(CollectionsKt.plus((Collection<? extends JsonObject>) r02.getGroup(), this.$item)));
        this.$appendedTo.element = r02;
    }
}
