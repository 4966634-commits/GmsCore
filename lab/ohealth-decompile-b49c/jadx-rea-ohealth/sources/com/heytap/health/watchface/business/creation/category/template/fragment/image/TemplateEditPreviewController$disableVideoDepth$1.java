package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.nsh;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$disableVideoDepth$1", f = "TemplateEditPreviewController.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9}, l = {2196, 2202, 2207, 2211, 2212, 2218, 2228, 2233, 2240, 2241}, m = "invokeSuspend", n = {"savedRegion", "outlineFusedPath", "offTemplate", "applyStarted", "strokeOn", "savedRegion", "outlineFusedPath", "offTemplate", "placeholderItem", "applyStarted", "strokeOn", "savedRegion", "outlineFusedPath", "offTemplate", "placeholderItem", "applyStarted", "strokeOn", "savedRegion", "outlineFusedPath", "offTemplate", "placeholderItem", "applyStarted", "strokeOn", "savedRegion", "outlineFusedPath", "offTemplate", "placeholderItem", "applyStarted", "strokeOn", "savedRegion", "outlineFusedPath", "offTemplate", "placeholderItem", "applyStarted", "strokeOn", "savedRegion", "outlineFusedPath", "offTemplate", "placeholderItem", "applyStarted", "strokeOn", "ok", "savedRegion", "outlineFusedPath", "offTemplate", "placeholderItem", "applyStarted", "strokeOn", "ok", "savedRegion", "outlineFusedPath", "offTemplate", "placeholderItem", "applyStarted", "strokeOn", "ok", "savedRegion", "outlineFusedPath", "offTemplate", "placeholderItem", "applyStarted", "strokeOn", "ok"}, s = {"L$0", "L$1", "L$2", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "Z$1"})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$disableVideoDepth$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ nsh $fileStore;
    final /* synthetic */ int $generation;
    final /* synthetic */ Function2<Boolean, Boolean, Unit> $onResult;
    final /* synthetic */ int $opGen;
    final /* synthetic */ long $perfStartMs;
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
    final /* synthetic */ TemplateImageItem $template;
    final /* synthetic */ String $videoUri;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    boolean Z$1;
    int label;
    final /* synthetic */ TemplateEditPreviewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TemplateEditPreviewController$disableVideoDepth$1(TemplateEditPreviewController templateEditPreviewController, int i, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, int i2, TemplateImageItem templateImageItem, Function2<? super Boolean, ? super Boolean, Unit> function2, String str, nsh nshVar, long j, Continuation<? super TemplateEditPreviewController$disableVideoDepth$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditPreviewController;
        this.$opGen = i;
        this.$session = aVar;
        this.$generation = i2;
        this.$template = templateImageItem;
        this.$onResult = function2;
        this.$videoUri = str;
        this.$fileStore = nshVar;
        this.$perfStartMs = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditPreviewController$disableVideoDepth$1(this.this$0, this.$opGen, this.$session, this.$generation, this.$template, this.$onResult, this.$videoUri, this.$fileStore, this.$perfStartMs, continuation);
    }

    /*  JADX ERROR: Types fix failed
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:183)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:242)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0032: MOVE (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:10:0x0032 */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0036: MOVE (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:12:0x0036 */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x005c: MOVE (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:17:0x005c */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0060: MOVE (r9 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:19:0x0060 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r87) {
        /*
            Method dump skipped, instructions count: 1654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$disableVideoDepth$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditPreviewController$disableVideoDepth$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
