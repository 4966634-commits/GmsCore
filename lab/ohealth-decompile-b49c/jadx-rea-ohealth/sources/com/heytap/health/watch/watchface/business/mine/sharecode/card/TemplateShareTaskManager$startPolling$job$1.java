package com.heytap.health.watch.watchface.business.mine.sharecode.card;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.mine.sharecode.card.TemplateShareTaskManager$startPolling$job$1", f = "TemplateShareTaskManager.kt", i = {0, 0, 0}, l = {463}, m = "invokeSuspend", n = {"$this$launch", "detailStep", "detailVisible"}, s = {"L$0", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nTemplateShareTaskManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateShareTaskManager.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/card/TemplateShareTaskManager$startPolling$job$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1092:1\n1#2:1093\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateShareTaskManager$startPolling$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $shareId;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateShareTaskManager$startPolling$job$1(long j, Continuation<? super TemplateShareTaskManager$startPolling$job$1> continuation) {
        super(2, continuation);
        this.$shareId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateShareTaskManager$startPolling$job$1 templateShareTaskManager$startPolling$job$1 = new TemplateShareTaskManager$startPolling$job$1(this.$shareId, continuation);
        templateShareTaskManager$startPolling$job$1.L$0 = obj;
        return templateShareTaskManager$startPolling$job$1;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:32:0x006b, B:34:0x0071], limit reached: 121 */
    /* JADX WARN: Path cross not found for [B:34:0x0071, B:32:0x006b], limit reached: 121 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002e A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:6:0x0012, B:25:0x0054, B:13:0x0025, B:22:0x003f, B:16:0x002e, B:18:0x0036, B:27:0x005a, B:32:0x006b, B:34:0x0071, B:36:0x007b, B:49:0x00ae, B:51:0x00bc, B:64:0x00ef, B:69:0x0107, B:71:0x010f, B:72:0x0117, B:74:0x011f, B:75:0x0141, B:77:0x014b, B:90:0x017e, B:92:0x0186, B:105:0x01b9, B:108:0x01c3, B:110:0x01cb, B:68:0x00fd, B:30:0x0063, B:65:0x00f1), top: B:127:0x0012, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:6:0x0012, B:25:0x0054, B:13:0x0025, B:22:0x003f, B:16:0x002e, B:18:0x0036, B:27:0x005a, B:32:0x006b, B:34:0x0071, B:36:0x007b, B:49:0x00ae, B:51:0x00bc, B:64:0x00ef, B:69:0x0107, B:71:0x010f, B:72:0x0117, B:74:0x011f, B:75:0x0141, B:77:0x014b, B:90:0x017e, B:92:0x0186, B:105:0x01b9, B:108:0x01c3, B:110:0x01cb, B:68:0x00fd, B:30:0x0063, B:65:0x00f1), top: B:127:0x0012, inners: #5 }] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0051 -> B:25:0x0054). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.watch.watchface.business.mine.sharecode.card.TemplateShareTaskManager$startPolling$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateShareTaskManager$startPolling$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
