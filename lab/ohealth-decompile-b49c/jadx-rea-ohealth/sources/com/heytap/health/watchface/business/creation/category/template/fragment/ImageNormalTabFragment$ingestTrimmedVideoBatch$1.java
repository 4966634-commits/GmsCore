package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditPresenter;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.IngestTrimmedVideoSlotUseCase;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.heytap.health.watchface.business.creation.category.template.preview.TimeRenderMode;
import com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimResult;
import com.oplus.aiunit.vision.SLRsp;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.qnm;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment$ingestTrimmedVideoBatch$1", f = "ImageNormalTabFragment.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, l = {859, 899, 940, 949}, m = "invokeSuspend", n = {"editActivity", "scopedRoot", "current", "addedItems", "pendingSmartStyles", "frameItem", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "$this$forEach$iv", "element$iv", "trimResult", "widgetId", "trimmedUri", "$i$f$forEach", "$i$a$-forEach-ImageNormalTabFragment$ingestTrimmedVideoBatch$1$2", "editActivity", "scopedRoot", "current", "addedItems", "pendingSmartStyles", "frameItem", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "$this$forEach$iv", "element$iv", "trimResult", "widgetId", "newItem", "trimmedUri", "originVideo", "coverSrc", "overQuotaDraft", "$i$f$forEach", "$i$a$-forEach-ImageNormalTabFragment$ingestTrimmedVideoBatch$1$2", "overQuota", "existingVideoSlotCount", "editActivity", "scopedRoot", "current", "addedItems", "pendingSmartStyles", "frameItem", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "$this$forEach$iv", "element$iv", "item", "styleId", "$i$f$forEach", "$i$a$-forEach-ImageNormalTabFragment$ingestTrimmedVideoBatch$1$3", "index", "editActivity", "scopedRoot", "current", "addedItems", "pendingSmartStyles", "frameItem", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$11", "L$12", "L$13", "L$14", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$11", "L$12", "L$13", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"})
@SourceDebugExtension({"SMAP\nImageNormalTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageNormalTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageNormalTabFragment$ingestTrimmedVideoBatch$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1224:1\n1869#2:1225\n1788#2,4:1226\n1870#2:1231\n1869#2:1232\n360#2,7:1233\n1870#2:1240\n774#2:1241\n865#2,2:1242\n1#3:1230\n*S KotlinDebug\n*F\n+ 1 ImageNormalTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageNormalTabFragment$ingestTrimmedVideoBatch$1\n*L\n851#1:1225\n876#1:1226,4\n851#1:1231\n937#1:1232\n938#1:1233,7\n937#1:1240\n950#1:1241\n950#1:1242,2\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageNormalTabFragment$ingestTrimmedVideoBatch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<TemplateVideoTrimResult> $resultItems;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$16;
    Object L$17;
    Object L$18;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ ImageNormalTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageNormalTabFragment$ingestTrimmedVideoBatch$1(ImageNormalTabFragment imageNormalTabFragment, List<TemplateVideoTrimResult> list, Continuation<? super ImageNormalTabFragment$ingestTrimmedVideoBatch$1> continuation) {
        super(2, continuation);
        this.this$0 = imageNormalTabFragment;
        this.$resultItems = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageNormalTabFragment$ingestTrimmedVideoBatch$1(this.this$0, this.$resultItems, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0673 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:9:0x0038, B:146:0x0811, B:148:0x083c, B:16:0x007e, B:114:0x06ad, B:116:0x06b3, B:117:0x06d0, B:119:0x06d6, B:126:0x0707, B:123:0x06f3, B:133:0x077e, B:135:0x07a0, B:136:0x07af, B:138:0x07b5, B:140:0x07c2, B:141:0x07c6, B:19:0x00d6, B:92:0x04c3, B:94:0x04c7, B:34:0x01fb, B:36:0x0201, B:39:0x022c, B:41:0x0265, B:46:0x027a, B:48:0x0280, B:53:0x028f, B:57:0x0314, B:59:0x031a, B:60:0x032e, B:62:0x0339, B:78:0x036e, B:80:0x03aa, B:82:0x03b0, B:85:0x03b8, B:88:0x03c6, B:106:0x0621, B:109:0x0655, B:65:0x0344, B:66:0x0349, B:68:0x034f, B:70:0x035b, B:72:0x0361, B:111:0x0673, B:113:0x0684, B:96:0x04f2, B:98:0x05ad, B:103:0x05b7, B:104:0x05c2, B:22:0x0132, B:25:0x015b, B:27:0x0174, B:30:0x017c, B:32:0x01d6, B:33:0x01e4, B:154:0x0867), top: B:163:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x06b3 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:9:0x0038, B:146:0x0811, B:148:0x083c, B:16:0x007e, B:114:0x06ad, B:116:0x06b3, B:117:0x06d0, B:119:0x06d6, B:126:0x0707, B:123:0x06f3, B:133:0x077e, B:135:0x07a0, B:136:0x07af, B:138:0x07b5, B:140:0x07c2, B:141:0x07c6, B:19:0x00d6, B:92:0x04c3, B:94:0x04c7, B:34:0x01fb, B:36:0x0201, B:39:0x022c, B:41:0x0265, B:46:0x027a, B:48:0x0280, B:53:0x028f, B:57:0x0314, B:59:0x031a, B:60:0x032e, B:62:0x0339, B:78:0x036e, B:80:0x03aa, B:82:0x03b0, B:85:0x03b8, B:88:0x03c6, B:106:0x0621, B:109:0x0655, B:65:0x0344, B:66:0x0349, B:68:0x034f, B:70:0x035b, B:72:0x0361, B:111:0x0673, B:113:0x0684, B:96:0x04f2, B:98:0x05ad, B:103:0x05b7, B:104:0x05c2, B:22:0x0132, B:25:0x015b, B:27:0x0174, B:30:0x017c, B:32:0x01d6, B:33:0x01e4, B:154:0x0867), top: B:163:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x077e A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:9:0x0038, B:146:0x0811, B:148:0x083c, B:16:0x007e, B:114:0x06ad, B:116:0x06b3, B:117:0x06d0, B:119:0x06d6, B:126:0x0707, B:123:0x06f3, B:133:0x077e, B:135:0x07a0, B:136:0x07af, B:138:0x07b5, B:140:0x07c2, B:141:0x07c6, B:19:0x00d6, B:92:0x04c3, B:94:0x04c7, B:34:0x01fb, B:36:0x0201, B:39:0x022c, B:41:0x0265, B:46:0x027a, B:48:0x0280, B:53:0x028f, B:57:0x0314, B:59:0x031a, B:60:0x032e, B:62:0x0339, B:78:0x036e, B:80:0x03aa, B:82:0x03b0, B:85:0x03b8, B:88:0x03c6, B:106:0x0621, B:109:0x0655, B:65:0x0344, B:66:0x0349, B:68:0x034f, B:70:0x035b, B:72:0x0361, B:111:0x0673, B:113:0x0684, B:96:0x04f2, B:98:0x05ad, B:103:0x05b7, B:104:0x05c2, B:22:0x0132, B:25:0x015b, B:27:0x0174, B:30:0x017c, B:32:0x01d6, B:33:0x01e4, B:154:0x0867), top: B:163:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x083c A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #0 {all -> 0x003d, blocks: (B:9:0x0038, B:146:0x0811, B:148:0x083c, B:16:0x007e, B:114:0x06ad, B:116:0x06b3, B:117:0x06d0, B:119:0x06d6, B:126:0x0707, B:123:0x06f3, B:133:0x077e, B:135:0x07a0, B:136:0x07af, B:138:0x07b5, B:140:0x07c2, B:141:0x07c6, B:19:0x00d6, B:92:0x04c3, B:94:0x04c7, B:34:0x01fb, B:36:0x0201, B:39:0x022c, B:41:0x0265, B:46:0x027a, B:48:0x0280, B:53:0x028f, B:57:0x0314, B:59:0x031a, B:60:0x032e, B:62:0x0339, B:78:0x036e, B:80:0x03aa, B:82:0x03b0, B:85:0x03b8, B:88:0x03c6, B:106:0x0621, B:109:0x0655, B:65:0x0344, B:66:0x0349, B:68:0x034f, B:70:0x035b, B:72:0x0361, B:111:0x0673, B:113:0x0684, B:96:0x04f2, B:98:0x05ad, B:103:0x05b7, B:104:0x05c2, B:22:0x0132, B:25:0x015b, B:27:0x0174, B:30:0x017c, B:32:0x01d6, B:33:0x01e4, B:154:0x0867), top: B:163:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0856 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0201 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:9:0x0038, B:146:0x0811, B:148:0x083c, B:16:0x007e, B:114:0x06ad, B:116:0x06b3, B:117:0x06d0, B:119:0x06d6, B:126:0x0707, B:123:0x06f3, B:133:0x077e, B:135:0x07a0, B:136:0x07af, B:138:0x07b5, B:140:0x07c2, B:141:0x07c6, B:19:0x00d6, B:92:0x04c3, B:94:0x04c7, B:34:0x01fb, B:36:0x0201, B:39:0x022c, B:41:0x0265, B:46:0x027a, B:48:0x0280, B:53:0x028f, B:57:0x0314, B:59:0x031a, B:60:0x032e, B:62:0x0339, B:78:0x036e, B:80:0x03aa, B:82:0x03b0, B:85:0x03b8, B:88:0x03c6, B:106:0x0621, B:109:0x0655, B:65:0x0344, B:66:0x0349, B:68:0x034f, B:70:0x035b, B:72:0x0361, B:111:0x0673, B:113:0x0684, B:96:0x04f2, B:98:0x05ad, B:103:0x05b7, B:104:0x05c2, B:22:0x0132, B:25:0x015b, B:27:0x0174, B:30:0x017c, B:32:0x01d6, B:33:0x01e4, B:154:0x0867), top: B:163:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0280 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:9:0x0038, B:146:0x0811, B:148:0x083c, B:16:0x007e, B:114:0x06ad, B:116:0x06b3, B:117:0x06d0, B:119:0x06d6, B:126:0x0707, B:123:0x06f3, B:133:0x077e, B:135:0x07a0, B:136:0x07af, B:138:0x07b5, B:140:0x07c2, B:141:0x07c6, B:19:0x00d6, B:92:0x04c3, B:94:0x04c7, B:34:0x01fb, B:36:0x0201, B:39:0x022c, B:41:0x0265, B:46:0x027a, B:48:0x0280, B:53:0x028f, B:57:0x0314, B:59:0x031a, B:60:0x032e, B:62:0x0339, B:78:0x036e, B:80:0x03aa, B:82:0x03b0, B:85:0x03b8, B:88:0x03c6, B:106:0x0621, B:109:0x0655, B:65:0x0344, B:66:0x0349, B:68:0x034f, B:70:0x035b, B:72:0x0361, B:111:0x0673, B:113:0x0684, B:96:0x04f2, B:98:0x05ad, B:103:0x05b7, B:104:0x05c2, B:22:0x0132, B:25:0x015b, B:27:0x0174, B:30:0x017c, B:32:0x01d6, B:33:0x01e4, B:154:0x0867), top: B:163:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x031a A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:9:0x0038, B:146:0x0811, B:148:0x083c, B:16:0x007e, B:114:0x06ad, B:116:0x06b3, B:117:0x06d0, B:119:0x06d6, B:126:0x0707, B:123:0x06f3, B:133:0x077e, B:135:0x07a0, B:136:0x07af, B:138:0x07b5, B:140:0x07c2, B:141:0x07c6, B:19:0x00d6, B:92:0x04c3, B:94:0x04c7, B:34:0x01fb, B:36:0x0201, B:39:0x022c, B:41:0x0265, B:46:0x027a, B:48:0x0280, B:53:0x028f, B:57:0x0314, B:59:0x031a, B:60:0x032e, B:62:0x0339, B:78:0x036e, B:80:0x03aa, B:82:0x03b0, B:85:0x03b8, B:88:0x03c6, B:106:0x0621, B:109:0x0655, B:65:0x0344, B:66:0x0349, B:68:0x034f, B:70:0x035b, B:72:0x0361, B:111:0x0673, B:113:0x0684, B:96:0x04f2, B:98:0x05ad, B:103:0x05b7, B:104:0x05c2, B:22:0x0132, B:25:0x015b, B:27:0x0174, B:30:0x017c, B:32:0x01d6, B:33:0x01e4, B:154:0x0867), top: B:163:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x032e A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:9:0x0038, B:146:0x0811, B:148:0x083c, B:16:0x007e, B:114:0x06ad, B:116:0x06b3, B:117:0x06d0, B:119:0x06d6, B:126:0x0707, B:123:0x06f3, B:133:0x077e, B:135:0x07a0, B:136:0x07af, B:138:0x07b5, B:140:0x07c2, B:141:0x07c6, B:19:0x00d6, B:92:0x04c3, B:94:0x04c7, B:34:0x01fb, B:36:0x0201, B:39:0x022c, B:41:0x0265, B:46:0x027a, B:48:0x0280, B:53:0x028f, B:57:0x0314, B:59:0x031a, B:60:0x032e, B:62:0x0339, B:78:0x036e, B:80:0x03aa, B:82:0x03b0, B:85:0x03b8, B:88:0x03c6, B:106:0x0621, B:109:0x0655, B:65:0x0344, B:66:0x0349, B:68:0x034f, B:70:0x035b, B:72:0x0361, B:111:0x0673, B:113:0x0684, B:96:0x04f2, B:98:0x05ad, B:103:0x05b7, B:104:0x05c2, B:22:0x0132, B:25:0x015b, B:27:0x0174, B:30:0x017c, B:32:0x01d6, B:33:0x01e4, B:154:0x0867), top: B:163:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x04c7 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:9:0x0038, B:146:0x0811, B:148:0x083c, B:16:0x007e, B:114:0x06ad, B:116:0x06b3, B:117:0x06d0, B:119:0x06d6, B:126:0x0707, B:123:0x06f3, B:133:0x077e, B:135:0x07a0, B:136:0x07af, B:138:0x07b5, B:140:0x07c2, B:141:0x07c6, B:19:0x00d6, B:92:0x04c3, B:94:0x04c7, B:34:0x01fb, B:36:0x0201, B:39:0x022c, B:41:0x0265, B:46:0x027a, B:48:0x0280, B:53:0x028f, B:57:0x0314, B:59:0x031a, B:60:0x032e, B:62:0x0339, B:78:0x036e, B:80:0x03aa, B:82:0x03b0, B:85:0x03b8, B:88:0x03c6, B:106:0x0621, B:109:0x0655, B:65:0x0344, B:66:0x0349, B:68:0x034f, B:70:0x035b, B:72:0x0361, B:111:0x0673, B:113:0x0684, B:96:0x04f2, B:98:0x05ad, B:103:0x05b7, B:104:0x05c2, B:22:0x0132, B:25:0x015b, B:27:0x0174, B:30:0x017c, B:32:0x01d6, B:33:0x01e4, B:154:0x0867), top: B:163:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x04f2 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:9:0x0038, B:146:0x0811, B:148:0x083c, B:16:0x007e, B:114:0x06ad, B:116:0x06b3, B:117:0x06d0, B:119:0x06d6, B:126:0x0707, B:123:0x06f3, B:133:0x077e, B:135:0x07a0, B:136:0x07af, B:138:0x07b5, B:140:0x07c2, B:141:0x07c6, B:19:0x00d6, B:92:0x04c3, B:94:0x04c7, B:34:0x01fb, B:36:0x0201, B:39:0x022c, B:41:0x0265, B:46:0x027a, B:48:0x0280, B:53:0x028f, B:57:0x0314, B:59:0x031a, B:60:0x032e, B:62:0x0339, B:78:0x036e, B:80:0x03aa, B:82:0x03b0, B:85:0x03b8, B:88:0x03c6, B:106:0x0621, B:109:0x0655, B:65:0x0344, B:66:0x0349, B:68:0x034f, B:70:0x035b, B:72:0x0361, B:111:0x0673, B:113:0x0684, B:96:0x04f2, B:98:0x05ad, B:103:0x05b7, B:104:0x05c2, B:22:0x0132, B:25:0x015b, B:27:0x0174, B:30:0x017c, B:32:0x01d6, B:33:0x01e4, B:154:0x0867), top: B:163:0x000e }] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0655 -> B:110:0x066c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x0766 -> B:130:0x076e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:131:0x0771 -> B:132:0x077a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0224 -> B:110:0x066c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x04bd -> B:92:0x04c3). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TemplateFrameItem selectedItem;
        String str;
        ArrayList arrayList;
        final TemplateEditActivity templateEditActivity;
        List<TemplateImageItem> list;
        ArrayList arrayList2;
        Ref.IntRef intRef;
        Ref.IntRef intRef2;
        Object obj2;
        ImageNormalTabFragment imageNormalTabFragment;
        Iterator it;
        int i;
        Iterator it2;
        int i2;
        TemplateFrameItem templateFrameItem;
        ArrayList arrayList3;
        Ref.IntRef intRef3;
        Ref.IntRef intRef4;
        String str2;
        List<TemplateImageItem> list2;
        ArrayList arrayList4;
        Object obj3;
        TemplateImageItem templateImageItem;
        String str3;
        String str4;
        TemplateVideoTrimResult templateVideoTrimResult;
        Object next;
        ImageNormalTabFragment imageNormalTabFragment2;
        int i3;
        Iterator it3;
        String str5;
        String str6;
        int i4;
        TemplateImageItem templateImageItem2;
        int i5;
        Iterator it4;
        List<TemplateImageItem> list3;
        String str7;
        ImageNormalTabFragment imageNormalTabFragment3;
        TemplateFrameItem templateFrameItem2;
        ArrayList arrayList5;
        Iterable iterable;
        Iterable iterable2;
        Ref.IntRef intRef5;
        Ref.IntRef intRef6;
        int i6;
        int i7;
        String str8;
        boolean z;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVarQ0;
        boolean z2;
        Object objC;
        TemplateEditActivity templateEditActivity2;
        Ref.IntRef intRef7;
        Ref.IntRef intRef8;
        View view;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = this.label;
        String str9 = " mediaType=";
        try {
            if (i8 == 0) {
                ResultKt.throwOnFailure(obj);
                FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
                Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
                TemplateEditActivity templateEditActivity3 = (TemplateEditActivity) fragmentActivityRequireActivity;
                String strS0 = ((TemplateEditPresenter) templateEditActivity3.pa()).S0();
                if (strS0 != null && !StringsKt.isBlank(strS0)) {
                    List<TemplateImageItem> mutableList = CollectionsKt.toMutableList((Collection) this.this$0.p0().g1().getValue().getImage().b());
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    selectedItem = this.this$0.p0().g1().getValue().getFrame().getSelectedItem();
                    Ref.IntRef intRef9 = new Ref.IntRef();
                    intRef9.element = TemplateImageItem.DEFAULT_WIDTH;
                    Ref.IntRef intRef10 = new Ref.IntRef();
                    intRef10.element = TemplateImageItem.DEFAULT_HEIGHT;
                    Proto.DeviceInfo deviceInfoM0 = this.this$0.m0();
                    if (deviceInfoM0 != null) {
                        intRef9.element = deviceInfoM0.getScreenWidth();
                        intRef10.element = deviceInfoM0.getScreenHeight();
                        Unit unit = Unit.INSTANCE;
                    }
                    List<TemplateVideoTrimResult> list4 = this.$resultItems;
                    str = strS0;
                    arrayList = arrayList6;
                    templateEditActivity = templateEditActivity3;
                    list = mutableList;
                    arrayList2 = arrayList7;
                    intRef = intRef9;
                    intRef2 = intRef10;
                    obj2 = list4;
                    imageNormalTabFragment = this.this$0;
                    it = list4.iterator();
                    i = 0;
                    if (it.hasNext()) {
                    }
                }
                iin.e(this.this$0.getString(R$string.watch_face_video_save_fail));
                Unit unit2 = Unit.INSTANCE;
                this.this$0.isMediaEditorActive = false;
                View view2 = this.this$0.getView();
                if (view2 != null) {
                    final ImageNormalTabFragment imageNormalTabFragment4 = this.this$0;
                    Boxing.boxBoolean(view2.post(new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            ImageNormalTabFragment.C1(imageNormalTabFragment4);
                        }
                    }));
                }
                return unit2;
            }
            if (i8 == 1) {
                int i9 = this.I$1;
                i4 = this.I$0;
                String str10 = (String) this.L$14;
                String str11 = (String) this.L$13;
                TemplateVideoTrimResult templateVideoTrimResult2 = (TemplateVideoTrimResult) this.L$12;
                Object obj4 = this.L$11;
                it3 = (Iterator) this.L$10;
                ImageNormalTabFragment imageNormalTabFragment5 = (ImageNormalTabFragment) this.L$9;
                Object obj5 = (Iterable) this.L$8;
                Ref.IntRef intRef11 = (Ref.IntRef) this.L$7;
                Ref.IntRef intRef12 = (Ref.IntRef) this.L$6;
                TemplateFrameItem templateFrameItem3 = (TemplateFrameItem) this.L$5;
                ArrayList arrayList8 = (ArrayList) this.L$4;
                ArrayList arrayList9 = (ArrayList) this.L$3;
                List<TemplateImageItem> list5 = (List) this.L$2;
                String str12 = (String) this.L$1;
                TemplateEditActivity templateEditActivity4 = (TemplateEditActivity) this.L$0;
                ResultKt.throwOnFailure(obj);
                templateEditActivity = templateEditActivity4;
                str3 = str12;
                str4 = " mediaType=";
                templateFrameItem = templateFrameItem3;
                intRef3 = intRef12;
                intRef4 = intRef11;
                imageNormalTabFragment2 = imageNormalTabFragment5;
                i3 = i9;
                obj2 = obj5;
                list2 = list5;
                templateVideoTrimResult = templateVideoTrimResult2;
                obj3 = coroutine_suspended;
                arrayList3 = arrayList8;
                str5 = str10;
                str6 = str11;
                next = obj4;
                arrayList4 = arrayList9;
                templateImageItem2 = (TemplateImageItem) obj;
                if (templateImageItem2 != null) {
                }
                it = it2;
                coroutine_suspended = obj3;
                str9 = str2;
                intRef = intRef3;
                i = i2;
                if (it.hasNext()) {
                }
            } else {
                if (i8 != 2) {
                    if (i8 != 3) {
                        if (i8 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        arrayList5 = (ArrayList) this.L$3;
                        templateEditActivity2 = (TemplateEditActivity) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        templateEditActivity = templateEditActivity2;
                        this.this$0.p0().D1(((TemplateImageItem) CollectionsKt.first((List) arrayList5)).getRelatedId(), ((TemplateImageItem) CollectionsKt.first((List) arrayList5)).getDataSourceId(), Boxing.boxInt(0));
                        view = this.this$0.getView();
                        if (view != null) {
                            Boxing.boxBoolean(view.post(new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.d
                                @Override // java.lang.Runnable
                                public final void run() {
                                    templateEditActivity.qc();
                                }
                            }));
                        }
                        return Unit.INSTANCE;
                    }
                    int i10 = this.I$0;
                    it4 = (Iterator) this.L$10;
                    imageNormalTabFragment3 = (ImageNormalTabFragment) this.L$9;
                    iterable = (Iterable) this.L$8;
                    intRef6 = (Ref.IntRef) this.L$7;
                    intRef5 = (Ref.IntRef) this.L$6;
                    templateFrameItem2 = (TemplateFrameItem) this.L$5;
                    iterable2 = (ArrayList) this.L$4;
                    ArrayList arrayList10 = (ArrayList) this.L$3;
                    List<TemplateImageItem> list6 = (List) this.L$2;
                    str7 = (String) this.L$1;
                    TemplateEditActivity templateEditActivity5 = (TemplateEditActivity) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    List<TemplateImageItem> list7 = list6;
                    templateEditActivity = templateEditActivity5;
                    obj3 = coroutine_suspended;
                    i6 = i10;
                    arrayList5 = arrayList10;
                    list3 = list7;
                    if (!it4.hasNext()) {
                        Object next2 = it4.next();
                        Pair pair = (Pair) next2;
                        Iterable iterable3 = iterable;
                        TemplateImageItem templateImageItem3 = (TemplateImageItem) pair.component1();
                        String str13 = (String) pair.component2();
                        Iterator<TemplateImageItem> it5 = list3.iterator();
                        int i11 = 0;
                        while (true) {
                            if (!it5.hasNext()) {
                                intRef7 = intRef6;
                                intRef8 = intRef5;
                                i11 = -1;
                                break;
                            }
                            intRef7 = intRef6;
                            intRef8 = intRef5;
                            if (Intrinsics.areEqual(it5.next().getWidgetId(), templateImageItem3.getWidgetId())) {
                                break;
                            }
                            i11++;
                            intRef5 = intRef8;
                            intRef6 = intRef7;
                        }
                        int i12 = i11;
                        if (i12 >= 0) {
                            TemplateEditViewModel templateEditViewModelP0 = imageNormalTabFragment3.p0();
                            this.L$0 = templateEditActivity;
                            this.L$1 = str7;
                            this.L$2 = list3;
                            this.L$3 = arrayList5;
                            list7 = list3;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(iterable2);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(intRef8);
                            this.L$7 = SpillingKt.nullOutSpilledVariable(intRef7);
                            this.L$8 = SpillingKt.nullOutSpilledVariable(iterable3);
                            this.L$9 = imageNormalTabFragment3;
                            this.L$10 = it4;
                            this.L$11 = SpillingKt.nullOutSpilledVariable(next2);
                            this.L$12 = SpillingKt.nullOutSpilledVariable(templateImageItem3);
                            this.L$13 = SpillingKt.nullOutSpilledVariable(str13);
                            this.L$14 = null;
                            this.L$15 = null;
                            this.L$16 = null;
                            this.L$17 = null;
                            this.L$18 = null;
                            this.I$0 = i6;
                            this.I$1 = 0;
                            this.I$2 = i12;
                            this.label = 3;
                            if (templateEditViewModelP0.p0(templateImageItem3, i12, str13, this) != obj3) {
                                iterable = iterable3;
                                arrayList10 = arrayList5;
                                i10 = i6;
                                intRef5 = intRef8;
                                intRef6 = intRef7;
                                i6 = i10;
                                arrayList5 = arrayList10;
                                list3 = list7;
                                if (!it4.hasNext()) {
                                    List<TemplateImageItem> list8 = list3;
                                    Ref.IntRef intRef13 = intRef6;
                                    Ref.IntRef intRef14 = intRef5;
                                    if (this.this$0.p0().g1().getValue().getTimeRender().getMode() == TimeRenderMode.SMART) {
                                        TemplateEditViewModel templateEditViewModelP02 = this.this$0.p0();
                                        ArrayList arrayList11 = new ArrayList();
                                        for (Object obj6 : arrayList5) {
                                            if (((TemplateImageItem) obj6).isVideoSlot()) {
                                                arrayList11.add(obj6);
                                            }
                                        }
                                        this.L$0 = templateEditActivity;
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(list8);
                                        this.L$3 = arrayList5;
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(iterable2);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(templateFrameItem2);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(intRef14);
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(intRef13);
                                        this.L$8 = null;
                                        this.L$9 = null;
                                        this.L$10 = null;
                                        this.L$11 = null;
                                        this.L$12 = null;
                                        this.L$13 = null;
                                        this.L$14 = null;
                                        this.L$15 = null;
                                        this.L$16 = null;
                                        this.L$17 = null;
                                        this.L$18 = null;
                                        this.label = 4;
                                        if (templateEditViewModelP02.r0(arrayList11, str7, this) != obj3) {
                                            templateEditActivity2 = templateEditActivity;
                                            templateEditActivity = templateEditActivity2;
                                        }
                                    }
                                    this.this$0.p0().D1(((TemplateImageItem) CollectionsKt.first((List) arrayList5)).getRelatedId(), ((TemplateImageItem) CollectionsKt.first((List) arrayList5)).getDataSourceId(), Boxing.boxInt(0));
                                    view = this.this$0.getView();
                                    if (view != null) {
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        } else {
                            list7 = list3;
                            iterable = iterable3;
                            intRef5 = intRef8;
                            intRef6 = intRef7;
                            list3 = list7;
                            if (!it4.hasNext()) {
                            }
                        }
                    }
                    return obj3;
                }
                int i13 = this.I$0;
                TemplateImageItem templateImageItem4 = (TemplateImageItem) this.L$16;
                str6 = (String) this.L$13;
                Iterator it6 = (Iterator) this.L$10;
                ImageNormalTabFragment imageNormalTabFragment6 = (ImageNormalTabFragment) this.L$9;
                Object obj7 = (Iterable) this.L$8;
                Ref.IntRef intRef15 = (Ref.IntRef) this.L$7;
                Ref.IntRef intRef16 = (Ref.IntRef) this.L$6;
                TemplateFrameItem templateFrameItem4 = (TemplateFrameItem) this.L$5;
                ArrayList arrayList12 = (ArrayList) this.L$4;
                ArrayList arrayList13 = (ArrayList) this.L$3;
                List<TemplateImageItem> list9 = (List) this.L$2;
                String str14 = (String) this.L$1;
                TemplateEditActivity templateEditActivity6 = (TemplateEditActivity) this.L$0;
                ResultKt.throwOnFailure(obj);
                it2 = it6;
                obj3 = coroutine_suspended;
                i2 = i13;
                obj2 = obj7;
                arrayList3 = arrayList12;
                imageNormalTabFragment = imageNormalTabFragment6;
                intRef3 = intRef16;
                str2 = " mediaType=";
                TemplateImageItem templateImageItem5 = templateImageItem4;
                String str15 = str14;
                Object objF3 = obj;
                templateEditActivity = templateEditActivity6;
                SLRsp sLRsp = (SLRsp) objF3;
                if (sLRsp != null) {
                    hnp.g(imageNormalTabFragment.TAG, "overQuota smartLayout fail widgetId=" + str6);
                    iin.e(imageNormalTabFragment.getString(R$string.watch_face_video_save_fail));
                    arrayList = arrayList13;
                    list = list9;
                    intRef2 = intRef15;
                    selectedItem = templateFrameItem4;
                    arrayList2 = arrayList3;
                    str = str15;
                    it = it2;
                    coroutine_suspended = obj3;
                    str9 = str2;
                    intRef = intRef3;
                    i = i2;
                    if (it.hasNext()) {
                        next = it.next();
                        templateVideoTrimResult = (TemplateVideoTrimResult) next;
                        String widgetId = templateVideoTrimResult.getWidgetId();
                        String string = templateVideoTrimResult.getVideoUri().toString();
                        str4 = str9;
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        if (IngestTrimmedVideoSlotUseCase.INSTANCE.b(list, string)) {
                            intRef3 = intRef;
                            i2 = i;
                            obj3 = coroutine_suspended;
                            str2 = str4;
                            coroutine_suspended = obj3;
                            str9 = str2;
                            intRef = intRef3;
                            i = i2;
                            if (it.hasNext()) {
                                List<TemplateImageItem> list10 = list;
                                ArrayList arrayList14 = arrayList;
                                ArrayList arrayList15 = arrayList2;
                                Ref.IntRef intRef17 = intRef;
                                Ref.IntRef intRef18 = intRef2;
                                obj3 = coroutine_suspended;
                                if (!arrayList14.isEmpty()) {
                                    templateEditActivity.ec(Boxing.boxInt(0));
                                    this.this$0.p0().d2(list10, false);
                                    ImageNormalTabFragment imageNormalTabFragment7 = this.this$0;
                                    String str16 = str;
                                    it4 = arrayList15.iterator();
                                    list3 = list10;
                                    str7 = str16;
                                    imageNormalTabFragment3 = imageNormalTabFragment7;
                                    templateFrameItem2 = selectedItem;
                                    arrayList5 = arrayList14;
                                    iterable = arrayList15;
                                    iterable2 = iterable;
                                    intRef5 = intRef17;
                                    intRef6 = intRef18;
                                    i6 = 0;
                                    if (!it4.hasNext()) {
                                    }
                                    return obj3;
                                }
                                return Unit.INSTANCE;
                            }
                        } else {
                            Context applicationContext = imageNormalTabFragment.requireContext().getApplicationContext();
                            Object obj8 = coroutine_suspended;
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            IngestTrimmedVideoSlotUseCase ingestTrimmedVideoSlotUseCase = new IngestTrimmedVideoSlotUseCase(applicationContext);
                            String string2 = templateVideoTrimResult.getCoverUri().toString();
                            TemplateSlotMediaType mediaType = templateVideoTrimResult.getMediaType();
                            qnm qnmVarC1 = imageNormalTabFragment.p0().c1();
                            int i14 = intRef.element;
                            int i15 = intRef2.element;
                            com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVarQ02 = imageNormalTabFragment.q0();
                            if (aVarQ02 != null) {
                                i7 = i15;
                                boolean supportsVideoDof = aVarQ02.getSupportsVideoDof();
                                str8 = string2;
                                z = true;
                                boolean z3 = supportsVideoDof;
                                aVarQ0 = imageNormalTabFragment.q0();
                                if (aVarQ0 == null) {
                                    z2 = z3;
                                    boolean z4 = aVarQ0.getSupportsFrameSplit() == z;
                                    this.L$0 = templateEditActivity;
                                    this.L$1 = str;
                                    this.L$2 = list;
                                    this.L$3 = arrayList;
                                    this.L$4 = arrayList2;
                                    this.L$5 = selectedItem;
                                    this.L$6 = intRef;
                                    this.L$7 = intRef2;
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(obj2);
                                    this.L$9 = imageNormalTabFragment;
                                    this.L$10 = it;
                                    this.L$11 = SpillingKt.nullOutSpilledVariable(next);
                                    this.L$12 = SpillingKt.nullOutSpilledVariable(templateVideoTrimResult);
                                    this.L$13 = widgetId;
                                    this.L$14 = SpillingKt.nullOutSpilledVariable(string);
                                    this.L$15 = null;
                                    this.L$16 = null;
                                    this.L$17 = null;
                                    this.L$18 = null;
                                    this.I$0 = i;
                                    this.I$1 = 0;
                                    this.label = 1;
                                    Ref.IntRef intRef19 = intRef;
                                    Ref.IntRef intRef20 = intRef2;
                                    int i16 = i;
                                    List<TemplateImageItem> list11 = list;
                                    ArrayList arrayList16 = arrayList;
                                    ArrayList arrayList17 = arrayList2;
                                    ImageNormalTabFragment imageNormalTabFragment8 = imageNormalTabFragment;
                                    Iterator it7 = it;
                                    objC = ingestTrimmedVideoSlotUseCase.c(widgetId, string, str, qnmVarC1, selectedItem, i14, i7, z2, z4, str8, mediaType, this);
                                    obj3 = obj8;
                                    if (objC == obj3) {
                                        return obj3;
                                    }
                                    obj = objC;
                                    str3 = str;
                                    templateFrameItem = selectedItem;
                                    it3 = it7;
                                    arrayList4 = arrayList16;
                                    arrayList3 = arrayList17;
                                    imageNormalTabFragment2 = imageNormalTabFragment8;
                                    intRef3 = intRef19;
                                    intRef4 = intRef20;
                                    list2 = list11;
                                    i3 = 0;
                                    str5 = string;
                                    str6 = widgetId;
                                    i4 = i16;
                                    templateImageItem2 = (TemplateImageItem) obj;
                                    if (templateImageItem2 != null) {
                                        iin.e(imageNormalTabFragment2.getString(R$string.watch_face_video_save_fail));
                                        i2 = i4;
                                        it2 = it3;
                                        imageNormalTabFragment = imageNormalTabFragment2;
                                        str2 = str4;
                                        String str17 = str3;
                                        arrayList = arrayList4;
                                        list = list2;
                                        intRef2 = intRef4;
                                        arrayList2 = arrayList3;
                                        selectedItem = templateFrameItem;
                                        str = str17;
                                    } else {
                                        String str18 = str5;
                                        List<TemplateImageItem> list12 = list2;
                                        Object obj9 = obj3;
                                        if ((list12 instanceof Collection) && list12.isEmpty()) {
                                            i5 = 0;
                                        } else {
                                            Iterator it8 = list12.iterator();
                                            i5 = 0;
                                            while (it8.hasNext()) {
                                                if (((TemplateImageItem) it8.next()).isVideoSlot() && (i5 = i5 + 1) < 0) {
                                                    CollectionsKt.throwCountOverflow();
                                                }
                                            }
                                        }
                                        ?? r3 = i5 >= 6 ? 1 : 0;
                                        int i17 = i3;
                                        String str19 = imageNormalTabFragment2.TAG;
                                        i2 = i4;
                                        TemplateSlotMediaType mediaType2 = templateImageItem2.getMediaType();
                                        it2 = it3;
                                        StringBuilder sb = new StringBuilder();
                                        ImageNormalTabFragment imageNormalTabFragment9 = imageNormalTabFragment2;
                                        sb.append("ingestTrimmedVideoBatch gate widgetId=");
                                        sb.append(str6);
                                        sb.append(" existingVideoSlotCount=");
                                        sb.append(i5);
                                        sb.append(" max=6 overQuota=");
                                        sb.append((boolean) r3);
                                        str2 = str4;
                                        sb.append(str2);
                                        sb.append(mediaType2);
                                        hnp.d(str19, sb.toString());
                                        if (r3 == 0) {
                                            obj3 = obj9;
                                            imageNormalTabFragment = imageNormalTabFragment9;
                                            templateImageItem = templateImageItem2;
                                            int i18 = i2;
                                            Iterator it9 = it2;
                                            arrayList4.add(templateImageItem);
                                            list2.add(0, templateImageItem);
                                            imageNormalTabFragment.p0().l1();
                                            str = str3;
                                            i2 = i18;
                                            arrayList = arrayList4;
                                            list = list2;
                                            arrayList2 = arrayList3;
                                            selectedItem = templateFrameItem;
                                            it = it9;
                                            intRef2 = intRef4;
                                            coroutine_suspended = obj3;
                                            str9 = str2;
                                            intRef = intRef3;
                                            i = i2;
                                            if (it.hasNext()) {
                                            }
                                        } else {
                                            String cover = templateImageItem2.getCover();
                                            if (cover == null) {
                                                cover = templateImageItem2.getSourceUri();
                                            }
                                            String str20 = cover;
                                            if (str20 == null || StringsKt.isBlank(str20)) {
                                                String str21 = str3;
                                                obj3 = obj9;
                                                imageNormalTabFragment = imageNormalTabFragment9;
                                                hnp.g(imageNormalTabFragment.TAG, "overQuota skip: blank cover widgetId=" + str6);
                                                iin.e(imageNormalTabFragment.getString(R$string.watch_face_video_save_fail));
                                                arrayList = arrayList4;
                                                list = list2;
                                                intRef2 = intRef4;
                                                arrayList2 = arrayList3;
                                                selectedItem = templateFrameItem;
                                                str = str21;
                                            } else {
                                                TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItem2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, str20, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, TemplateSlotMediaType.IMAGE, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -20971521, -65537, 3, null);
                                                templateImageItem5 = templateImageItem2;
                                                this.L$0 = templateEditActivity;
                                                this.L$1 = str3;
                                                this.L$2 = list2;
                                                this.L$3 = arrayList4;
                                                this.L$4 = arrayList3;
                                                this.L$5 = templateFrameItem;
                                                this.L$6 = intRef3;
                                                this.L$7 = intRef4;
                                                this.L$8 = SpillingKt.nullOutSpilledVariable(obj2);
                                                imageNormalTabFragment = imageNormalTabFragment9;
                                                this.L$9 = imageNormalTabFragment;
                                                String str22 = str3;
                                                this.L$10 = it2;
                                                it2 = it2;
                                                this.L$11 = SpillingKt.nullOutSpilledVariable(next);
                                                this.L$12 = SpillingKt.nullOutSpilledVariable(templateVideoTrimResult);
                                                this.L$13 = str6;
                                                this.L$14 = SpillingKt.nullOutSpilledVariable(templateImageItem5);
                                                this.L$15 = SpillingKt.nullOutSpilledVariable(str18);
                                                this.L$16 = templateImageItem5;
                                                this.L$17 = SpillingKt.nullOutSpilledVariable(str20);
                                                this.L$18 = SpillingKt.nullOutSpilledVariable(templateImageItemCopy$default);
                                                this.I$0 = i2;
                                                i2 = i2;
                                                this.I$1 = i17;
                                                this.I$2 = r3;
                                                this.I$3 = i5;
                                                this.label = 2;
                                                objF3 = imageNormalTabFragment.F3(templateImageItemCopy$default, this);
                                                obj3 = obj9;
                                                if (objF3 == obj3) {
                                                    return obj3;
                                                }
                                                arrayList13 = arrayList4;
                                                list9 = list2;
                                                intRef15 = intRef4;
                                                templateFrameItem4 = templateFrameItem;
                                                str15 = str22;
                                                SLRsp sLRsp2 = (SLRsp) objF3;
                                                if (sLRsp2 != null) {
                                                    ArrayList arrayList18 = arrayList13;
                                                    TemplateImageItem templateImageItemValidBitmap$default = TemplateImageItem.validBitmap$default(sLRsp2.getImageItem(), null, 1, null);
                                                    nsh nshVarD = osh.d(str15, str6);
                                                    TemplateImageItem templateImageItemCopy$default2 = TemplateImageItem.copy$default(templateImageItemValidBitmap$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, osh.e(nshVarD, templateImageItem5.getSourceUri()), templateImageItemValidBitmap$default.getSourceUri(), false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, templateImageItem5.getMediaType(), null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -29360129, -65537, 3, null);
                                                    osh.a(nshVarD);
                                                    imageNormalTabFragment.batchHadOverQuotaVideoFrozen = true;
                                                    String matchedTimeStyleId = sLRsp2.getMatchedTimeStyleId();
                                                    if (matchedTimeStyleId != null) {
                                                        if (StringsKt.isBlank(matchedTimeStyleId)) {
                                                            matchedTimeStyleId = null;
                                                        }
                                                        if (matchedTimeStyleId != null) {
                                                            Boxing.boxBoolean(arrayList3.add(TuplesKt.to(templateImageItemCopy$default2, matchedTimeStyleId)));
                                                        }
                                                    }
                                                    String str23 = imageNormalTabFragment.TAG;
                                                    String sourceUri = templateImageItemCopy$default2.getSourceUri();
                                                    String cover2 = templateImageItemCopy$default2.getCover();
                                                    TemplateSlotMediaType mediaType3 = templateImageItemCopy$default2.getMediaType();
                                                    List<TemplateImageItem> list13 = list9;
                                                    String matchedTimeStyleId2 = sLRsp2.getMatchedTimeStyleId();
                                                    ImageNormalTabFragment imageNormalTabFragment10 = imageNormalTabFragment;
                                                    StringBuilder sb2 = new StringBuilder();
                                                    Ref.IntRef intRef21 = intRef15;
                                                    sb2.append("ingestTrimmedVideoBatch overQuota->static ok widgetId=");
                                                    sb2.append(str6);
                                                    sb2.append(" sourceUri=");
                                                    sb2.append(sourceUri);
                                                    sb2.append(" cover=");
                                                    sb2.append(cover2);
                                                    sb2.append(str2);
                                                    sb2.append(mediaType3);
                                                    sb2.append(" motionEnabled=false styleId=");
                                                    sb2.append(matchedTimeStyleId2);
                                                    hnp.d(str23, sb2.toString());
                                                    imageNormalTabFragment = imageNormalTabFragment10;
                                                    str3 = str15;
                                                    arrayList4 = arrayList18;
                                                    templateImageItem = templateImageItemCopy$default2;
                                                    list2 = list13;
                                                    templateFrameItem = templateFrameItem4;
                                                    intRef4 = intRef21;
                                                    int i182 = i2;
                                                    Iterator it92 = it2;
                                                    arrayList4.add(templateImageItem);
                                                    list2.add(0, templateImageItem);
                                                    imageNormalTabFragment.p0().l1();
                                                    str = str3;
                                                    i2 = i182;
                                                    arrayList = arrayList4;
                                                    list = list2;
                                                    arrayList2 = arrayList3;
                                                    selectedItem = templateFrameItem;
                                                    it = it92;
                                                    intRef2 = intRef4;
                                                    coroutine_suspended = obj3;
                                                    str9 = str2;
                                                    intRef = intRef3;
                                                    i = i2;
                                                    if (it.hasNext()) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    it = it2;
                                    coroutine_suspended = obj3;
                                    str9 = str2;
                                    intRef = intRef3;
                                    i = i2;
                                    if (it.hasNext()) {
                                    }
                                } else {
                                    z2 = z3;
                                }
                                this.L$0 = templateEditActivity;
                                this.L$1 = str;
                                this.L$2 = list;
                                this.L$3 = arrayList;
                                this.L$4 = arrayList2;
                                this.L$5 = selectedItem;
                                this.L$6 = intRef;
                                this.L$7 = intRef2;
                                this.L$8 = SpillingKt.nullOutSpilledVariable(obj2);
                                this.L$9 = imageNormalTabFragment;
                                this.L$10 = it;
                                this.L$11 = SpillingKt.nullOutSpilledVariable(next);
                                this.L$12 = SpillingKt.nullOutSpilledVariable(templateVideoTrimResult);
                                this.L$13 = widgetId;
                                this.L$14 = SpillingKt.nullOutSpilledVariable(string);
                                this.L$15 = null;
                                this.L$16 = null;
                                this.L$17 = null;
                                this.L$18 = null;
                                this.I$0 = i;
                                this.I$1 = 0;
                                this.label = 1;
                                Ref.IntRef intRef192 = intRef;
                                Ref.IntRef intRef202 = intRef2;
                                int i162 = i;
                                List<TemplateImageItem> list112 = list;
                                ArrayList arrayList162 = arrayList;
                                ArrayList arrayList172 = arrayList2;
                                ImageNormalTabFragment imageNormalTabFragment82 = imageNormalTabFragment;
                                Iterator it72 = it;
                                objC = ingestTrimmedVideoSlotUseCase.c(widgetId, string, str, qnmVarC1, selectedItem, i14, i7, z2, z4, str8, mediaType, this);
                                obj3 = obj8;
                                if (objC == obj3) {
                                }
                            } else {
                                i7 = i15;
                                str8 = string2;
                                z = true;
                            }
                            aVarQ0 = imageNormalTabFragment.q0();
                            if (aVarQ0 == null) {
                            }
                            this.L$0 = templateEditActivity;
                            this.L$1 = str;
                            this.L$2 = list;
                            this.L$3 = arrayList;
                            this.L$4 = arrayList2;
                            this.L$5 = selectedItem;
                            this.L$6 = intRef;
                            this.L$7 = intRef2;
                            this.L$8 = SpillingKt.nullOutSpilledVariable(obj2);
                            this.L$9 = imageNormalTabFragment;
                            this.L$10 = it;
                            this.L$11 = SpillingKt.nullOutSpilledVariable(next);
                            this.L$12 = SpillingKt.nullOutSpilledVariable(templateVideoTrimResult);
                            this.L$13 = widgetId;
                            this.L$14 = SpillingKt.nullOutSpilledVariable(string);
                            this.L$15 = null;
                            this.L$16 = null;
                            this.L$17 = null;
                            this.L$18 = null;
                            this.I$0 = i;
                            this.I$1 = 0;
                            this.label = 1;
                            Ref.IntRef intRef1922 = intRef;
                            Ref.IntRef intRef2022 = intRef2;
                            int i1622 = i;
                            List<TemplateImageItem> list1122 = list;
                            ArrayList arrayList1622 = arrayList;
                            ArrayList arrayList1722 = arrayList2;
                            ImageNormalTabFragment imageNormalTabFragment822 = imageNormalTabFragment;
                            Iterator it722 = it;
                            objC = ingestTrimmedVideoSlotUseCase.c(widgetId, string, str, qnmVarC1, selectedItem, i14, i7, z2, z4, str8, mediaType, this);
                            obj3 = obj8;
                            if (objC == obj3) {
                            }
                        }
                    }
                }
            }
        } finally {
            this.this$0.isMediaEditorActive = false;
            View view3 = this.this$0.getView();
            if (view3 != null) {
                final ImageNormalTabFragment imageNormalTabFragment11 = this.this$0;
                Boxing.boxBoolean(view3.post(new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageNormalTabFragment.C1(imageNormalTabFragment11);
                    }
                }));
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ImageNormalTabFragment$ingestTrimmedVideoBatch$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
