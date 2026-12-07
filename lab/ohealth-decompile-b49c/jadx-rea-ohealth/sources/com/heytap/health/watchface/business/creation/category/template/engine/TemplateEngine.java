package com.heytap.health.watchface.business.creation.category.template.engine;

import android.content.Context;
import androidx.collection.LruCache;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.TemplateEngine;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateParser;
import com.heytap.health.watchface.business.creation.category.template.engine.source.LocalAssetTemplateRepository;
import com.oplus.aiunit.vision.TemplateBundle;
import com.oplus.aiunit.vision.com;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jc0;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.tzm;
import com.oplus.aiunit.vision.xzm;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0015B#\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ.\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateEngine;", "", "Lcom/oplus/aiunit/vision/tzm;", "repository", "Lcom/oplus/aiunit/vision/xzm;", "resourceResolver", "", "cacheSize", "<init>", "(Lcom/oplus/aiunit/vision/tzm;Lcom/oplus/aiunit/vision/xzm;I)V", "", "templateId", "configFileName", "overrideRootDir", "Lcom/oplus/aiunit/vision/qnm;", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/Flow;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateLoadResult;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/tzm;", "b", "Lcom/oplus/aiunit/vision/xzm;", "Landroidx/collection/LruCache;", "c", "Landroidx/collection/LruCache;", "cache", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplateEngine {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    @Nullable
    public static volatile TemplateEngine f;

    @Nullable
    public static volatile String g;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final tzm repository;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final xzm resourceResolver;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final LruCache<String, qnm> cache;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateEngine$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "deviceUnique", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateEngine;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateEngine;", "TAG", "Ljava/lang/String;", "", "DEFAULT_CACHE_SIZE", "I", "DEFAULT_TEMPLATE_CONFIG_FILE", "instance", "Lcom/heytap/health/watchface/business/creation/category/template/engine/TemplateEngine;", "currentDeviceUnique", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.TemplateEngine$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TemplateEngine a(@NotNull Context context, @NotNull String deviceUnique) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deviceUnique, "deviceUnique");
            TemplateEngine templateEngine = TemplateEngine.f;
            if (templateEngine != null && Intrinsics.areEqual(TemplateEngine.g, deviceUnique)) {
                return templateEngine;
            }
            synchronized (this) {
                TemplateEngine templateEngine2 = TemplateEngine.f;
                if (templateEngine2 != null && Intrinsics.areEqual(TemplateEngine.g, deviceUnique)) {
                    return templateEngine2;
                }
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                LocalAssetTemplateRepository localAssetTemplateRepository = new LocalAssetTemplateRepository(applicationContext, deviceUnique, null, 4, null);
                Context applicationContext2 = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                TemplateEngine templateEngine3 = new TemplateEngine(localAssetTemplateRepository, new jc0(applicationContext2), 0, 4, null);
                TemplateEngine.f = templateEngine3;
                TemplateEngine.g = deviceUnique;
                hnp.d("TemplateEngine", "engine rebind deviceUnique=" + StringsKt.take(deviceUnique, 4));
                return templateEngine3;
            }
        }

        public Companion() {
        }
    }

    public TemplateEngine(@NotNull tzm repository, @NotNull xzm resourceResolver, int i) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(resourceResolver, "resourceResolver");
        this.repository = repository;
        this.resourceResolver = resourceResolver;
        this.cache = new LruCache<>(i);
        TemplateParser.i(new Function2() { // from class: com.oplus.aiunit.vision.gtm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TemplateEngine.b((String) obj, (String) obj2);
            }
        });
    }

    public static final Unit b(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        hnp.g(tag, message);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object h(TemplateEngine templateEngine, String str, String str2, String str3, Continuation continuation, int i, Object obj) throws Exception {
        if ((i & 2) != 0) {
            str2 = "template.json";
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return templateEngine.g(str, str2, str3, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull Continuation<? super qnm> continuation) throws Exception {
        TemplateEngine$load$1 templateEngine$load$1;
        if (continuation instanceof TemplateEngine$load$1) {
            templateEngine$load$1 = (TemplateEngine$load$1) continuation;
            int i = templateEngine$load$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateEngine$load$1.label = i - Integer.MIN_VALUE;
            } else {
                templateEngine$load$1 = new TemplateEngine$load$1(this, continuation);
            }
        }
        Object objA = templateEngine$load$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateEngine$load$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            tzm tzmVar = this.repository;
            templateEngine$load$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            templateEngine$load$1.L$1 = str2;
            templateEngine$load$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            templateEngine$load$1.label = 1;
            objA = tzmVar.a(str, str2, str3, templateEngine$load$1);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) templateEngine$load$1.L$1;
            ResultKt.throwOnFailure(objA);
        }
        TemplateBundle templateBundle = (TemplateBundle) objA;
        qnm qnmVar = new qnm(templateBundle.getConfig(), templateBundle.getRootDir(), new com(templateBundle.getRootDir(), 0, 0, 6, null), this.resourceResolver);
        hnp.d("TemplateEngine", "load templateId=" + qnmVar.j() + " version=" + qnmVar.m() + " config=" + str2);
        return qnmVar;
    }

    @NotNull
    public final Flow<TemplateLoadResult> i(@NotNull String templateId, @NotNull String configFileName, @Nullable String overrideRootDir) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(configFileName, "configFileName");
        return FlowKt.flow(new TemplateEngine$observe$1(this, templateId, configFileName, overrideRootDir, null));
    }

    public /* synthetic */ TemplateEngine(tzm tzmVar, xzm xzmVar, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(tzmVar, xzmVar, (i2 & 4) != 0 ? 2 : i);
    }
}
