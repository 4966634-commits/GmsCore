package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemResourceResp;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.ResourceSource;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/tog;", "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "resource", "", "redeemRootPath", "Lcom/oplus/aiunit/vision/ocd;", "", "c", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;Ljava/lang/String;)Lcom/oplus/aiunit/vision/ocd;", "Lcom/oplus/aiunit/vision/tog$a$a;", "plan", "g", "(Lcom/oplus/aiunit/vision/tog$a$a;)Lcom/oplus/aiunit/vision/ocd;", "e", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;Lcom/oplus/aiunit/vision/tog$a$a;)Lcom/oplus/aiunit/vision/ocd;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class tog {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/tog$a;", "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "resource", "", "redeemRootPath", "Lcom/oplus/aiunit/vision/tog$a$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;Ljava/lang/String;)Lcom/oplus/aiunit/vision/tog$a$a;", "Ljava/io/File;", "b", "()Ljava/io/File;", "TAG", "Ljava/lang/String;", "CACHE_DIR_NAME", "", "PROGRESS_COMPLETE", UserInfo.SEX_FEMALE, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.tog$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.tog$a$b */
        public static final /* synthetic */ class b {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ResourceSource.values().length];
                try {
                    iArr[ResourceSource.CREATION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ResourceSource.STORE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DownloadPlan a(@NotNull RedeemResourceResp resource, @Nullable String redeemRootPath) throws IOException {
            Intrinsics.checkNotNullParameter(resource, "resource");
            String str = "redeem_" + resource.getShareCode() + "_" + resource.getShareId() + "_config.zip";
            String str2 = "redeem_" + resource.getShareCode() + "_" + resource.getShareId() + "_user.zip";
            int i = b.$EnumSwitchMapping$0[resource.getResourceSource().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return new DownloadPlan(resource.getResourceSource(), vog.a.d(resource.getResourceUrl(), "resourceUrl"), null, null, str, str2, 12, null);
                }
                throw new NoWhenBranchMatchedException();
            }
            String string = redeemRootPath != null ? StringsKt.trim((CharSequence) redeemRootPath).toString() : null;
            if (string == null) {
                string = "";
            }
            String str3 = string;
            if (str3.length() == 0) {
                throw new IOException("missing redeemRootPath");
            }
            ResourceSource resourceSource = ResourceSource.CREATION;
            vog vogVar = vog.a;
            return new DownloadPlan(resourceSource, vogVar.d(resource.getResourceUrl(), "resourceUrl"), vogVar.d(resource.getConfigUrl(), "configUrl"), str3, str, str2);
        }

        @NotNull
        public final File b() {
            File file = new File(jf8.a().getCacheDir(), "redeem_download");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        }

        public Companion() {
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/tog$a$a;", "", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/ResourceSource;", "resourceSource", "", "resourceUrl", "configUrl", "redeemRootPath", "configZipName", "resourceZipName", "<init>", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/ResourceSource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/ResourceSource;", "d", "()Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/ResourceSource;", "b", "Ljava/lang/String;", "e", "c", "f", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.tog$a$a, reason: collision with other inner class name and from toString */
        public static final /* data */ class DownloadPlan {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final ResourceSource resourceSource;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String resourceUrl;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            @Nullable
            public final String configUrl;

            /* renamed from: d, reason: from kotlin metadata and from toString */
            @Nullable
            public final String redeemRootPath;

            /* renamed from: e, reason: from kotlin metadata and from toString */
            @NotNull
            public final String configZipName;

            /* renamed from: f, reason: from kotlin metadata and from toString */
            @NotNull
            public final String resourceZipName;

            public DownloadPlan(@NotNull ResourceSource resourceSource, @NotNull String resourceUrl, @Nullable String str, @Nullable String str2, @NotNull String configZipName, @NotNull String resourceZipName) {
                Intrinsics.checkNotNullParameter(resourceSource, "resourceSource");
                Intrinsics.checkNotNullParameter(resourceUrl, "resourceUrl");
                Intrinsics.checkNotNullParameter(configZipName, "configZipName");
                Intrinsics.checkNotNullParameter(resourceZipName, "resourceZipName");
                this.resourceSource = resourceSource;
                this.resourceUrl = resourceUrl;
                this.configUrl = str;
                this.redeemRootPath = str2;
                this.configZipName = configZipName;
                this.resourceZipName = resourceZipName;
            }

            @Nullable
            /* renamed from: a, reason: from getter */
            public final String getConfigUrl() {
                return this.configUrl;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final String getConfigZipName() {
                return this.configZipName;
            }

            @Nullable
            /* renamed from: c, reason: from getter */
            public final String getRedeemRootPath() {
                return this.redeemRootPath;
            }

            @NotNull
            /* renamed from: d, reason: from getter */
            public final ResourceSource getResourceSource() {
                return this.resourceSource;
            }

            @NotNull
            /* renamed from: e, reason: from getter */
            public final String getResourceUrl() {
                return this.resourceUrl;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DownloadPlan)) {
                    return false;
                }
                DownloadPlan downloadPlan = (DownloadPlan) other;
                return this.resourceSource == downloadPlan.resourceSource && Intrinsics.areEqual(this.resourceUrl, downloadPlan.resourceUrl) && Intrinsics.areEqual(this.configUrl, downloadPlan.configUrl) && Intrinsics.areEqual(this.redeemRootPath, downloadPlan.redeemRootPath) && Intrinsics.areEqual(this.configZipName, downloadPlan.configZipName) && Intrinsics.areEqual(this.resourceZipName, downloadPlan.resourceZipName);
            }

            @NotNull
            /* renamed from: f, reason: from getter */
            public final String getResourceZipName() {
                return this.resourceZipName;
            }

            public int hashCode() {
                int iHashCode = ((this.resourceSource.hashCode() * 31) + this.resourceUrl.hashCode()) * 31;
                String str = this.configUrl;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.redeemRootPath;
                return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.configZipName.hashCode()) * 31) + this.resourceZipName.hashCode();
            }

            @NotNull
            public String toString() {
                return "DownloadPlan(resourceSource=" + this.resourceSource + ", resourceUrl=" + this.resourceUrl + ", configUrl=" + this.configUrl + ", redeemRootPath=" + this.redeemRootPath + ", configZipName=" + this.configZipName + ", resourceZipName=" + this.resourceZipName + ")";
            }

            public /* synthetic */ DownloadPlan(ResourceSource resourceSource, String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(resourceSource, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, str4, str5);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResourceSource.values().length];
            try {
                iArr[ResourceSource.CREATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ResourceSource.STORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public static final c<T, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float apply(Float it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Float.valueOf(RangesKt.coerceIn(it.floatValue(), 0.0f, 100.0f));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public static final d<T> i = new d<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Float it) {
            Intrinsics.checkNotNullParameter(it, "it");
            hnp.a("RedeemDownloadHelper", "creation config progress=" + it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T1, T2, R> implements mk1 {
        public static final e<T1, T2, R> i = new e<>();

        @Override // com.oplus.aiunit.vision.mk1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float apply(Float configProgress, Float userProgress) {
            Intrinsics.checkNotNullParameter(configProgress, "configProgress");
            Intrinsics.checkNotNullParameter(userProgress, "userProgress");
            return Float.valueOf(RangesKt.coerceIn(Math.min(configProgress.floatValue(), userProgress.floatValue()), 0.0f, 99.0f));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T1, T2, R> implements mk1 {
        public static final f<T1, T2, R> i = new f<>();

        @Override // com.oplus.aiunit.vision.mk1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float apply(Float prev, Float curr) {
            Intrinsics.checkNotNullParameter(prev, "prev");
            Intrinsics.checkNotNullParameter(curr, "curr");
            return Float.valueOf(Math.max(prev.floatValue(), curr.floatValue()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T, R> implements g98 {
        public static final g<T, R> i = new g<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float apply(Float it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Float.valueOf(RangesKt.coerceIn(it.floatValue(), 0.0f, 100.0f));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h<T> implements a04 {
        public static final h<T> i = new h<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Float it) {
            Intrinsics.checkNotNullParameter(it, "it");
            hnp.a("RedeemDownloadHelper", "creation user progress=" + it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T, R> implements g98 {
        public static final i<T, R> i = new i<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float apply(Float it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Float.valueOf(RangesKt.coerceIn(it.floatValue(), 0.0f, 100.0f));
        }
    }

    public static final udd d(RedeemResourceResp redeemResourceResp, String str, tog togVar) throws IOException {
        Companion.DownloadPlan downloadPlanA = INSTANCE.a(redeemResourceResp, str);
        int i2 = b.$EnumSwitchMapping$0[downloadPlanA.getResourceSource().ordinal()];
        if (i2 == 1) {
            return togVar.e(redeemResourceResp, downloadPlanA);
        }
        if (i2 == 2) {
            return togVar.g(downloadPlanA);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final Float f(RedeemResourceResp redeemResourceResp, Companion.DownloadPlan downloadPlan, File file, File file2) throws Throwable {
        File file3;
        File file4;
        Throwable th;
        String string;
        try {
            vog vogVar = vog.a;
            long shareId = redeemResourceResp.getShareId();
            String shareCode = redeemResourceResp.getShareCode();
            String redeemRootPath = downloadPlan.getRedeemRootPath();
            try {
                if (redeemRootPath == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                File file5 = new File(redeemRootPath);
                String templateId = redeemResourceResp.getTemplateId();
                if (templateId != null) {
                    try {
                        string = templateId.toString();
                    } catch (Throwable th2) {
                        th = th2;
                        file3 = file;
                        file4 = file2;
                        file3.delete();
                        file4.delete();
                        throw th;
                    }
                } else {
                    string = null;
                }
                hnp.d("RedeemDownloadHelper", "redeem composed root=" + vogVar.a(shareId, shareCode, file5, file, file2, string).getAbsolutePath());
                file.delete();
                file2.delete();
                return Float.valueOf(100.0f);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                file3.delete();
                file4.delete();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            file3 = file;
            file4 = file2;
        }
    }

    @NotNull
    public final ocd<Float> c(@NotNull final RedeemResourceResp resource, @Nullable final String redeemRootPath) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        ocd<Float> ocdVarR = ocd.r(new gxl() { // from class: com.oplus.aiunit.vision.rog
            @Override // com.oplus.aiunit.vision.gxl
            public final Object get() {
                return tog.d(resource, redeemRootPath, this);
            }
        });
        Intrinsics.checkNotNullExpressionValue(ocdVarR, "defer(...)");
        return ocdVarR;
    }

    public final ocd<Float> e(final RedeemResourceResp resource, final Companion.DownloadPlan plan) {
        hnp.d("RedeemDownloadHelper", "downloadCreation configUrl=" + resource.getConfigUrl() + " resourceUrl=" + resource.getResourceUrl());
        File fileB = INSTANCE.b();
        final File file = new File(fileB, plan.getConfigZipName());
        final File file2 = new File(fileB, plan.getResourceZipName());
        pm7 pm7VarK = pm7.k();
        String configUrl = plan.getConfigUrl();
        if (configUrl == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ocd ocdVarE = pm7VarK.i(configUrl, fileB.getAbsolutePath(), plan.getConfigZipName()).D0(mqh.d()).e0(c.i).E(d.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarE, "doOnNext(...)");
        ocd ocdVarE2 = pm7.k().i(plan.getResourceUrl(), fileB.getAbsolutePath(), plan.getResourceZipName()).D0(mqh.d()).e0(g.i).E(h.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarE2, "doOnNext(...)");
        ocd ocdVarW = ocd.i(ocdVarE, ocdVarE2, e.i).v0(Float.valueOf(0.0f), f.i).w();
        Intrinsics.checkNotNullExpressionValue(ocdVarW, "distinctUntilChanged(...)");
        ocd ocdVarD0 = ocd.W(new Callable() { // from class: com.oplus.aiunit.vision.sog
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return tog.f(resource, plan, file, file2);
            }
        }).D0(mqh.d());
        Intrinsics.checkNotNullExpressionValue(ocdVarD0, "subscribeOn(...)");
        ocd<Float> ocdVarP = ocdVarW.p(ocdVarD0);
        Intrinsics.checkNotNullExpressionValue(ocdVarP, "concatWith(...)");
        return ocdVarP;
    }

    public final ocd<Float> g(Companion.DownloadPlan plan) {
        ocd ocdVarE0 = pm7.k().i(plan.getResourceUrl(), INSTANCE.b().getAbsolutePath(), plan.getResourceZipName()).D0(mqh.d()).e0(i.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarE0, "map(...)");
        return ocdVarE0;
    }
}
