package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u001d\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\rJ\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010'\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\"\u0010+\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\"R$\u00102\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001b\u00105\u001a\u00020,8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u00103\u001a\u0004\b4\u0010/R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00107¨\u00069"}, d2 = {"Lcom/oplus/aiunit/vision/veo;", "", "", "macAddress", "<init>", "(Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/hjo;", "listener", "", "e", "(Lcom/oplus/aiunit/vision/hjo;)V", "o", CmcdData.STREAM_TYPE_LIVE, "()V", "tempFilePath", CmcdData.OBJECT_TYPE_MANIFEST, "uniqueId", "Lcom/oplus/aiunit/vision/u51;", "dataManager", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/u51;)V", "q", "(Lcom/oplus/aiunit/vision/u51;)V", "n", "styleUniqueId", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "", "b", "Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "setDeleting", "(Z)V", "deleting", "c", CmcdData.STREAMING_FORMAT_HLS, "setCreating", "creating", "d", "k", "r", "transferring", "Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap;", "g", "()Landroid/graphics/Bitmap;", TtmlNode.TAG_P, "(Landroid/graphics/Bitmap;)V", "backBitmap", "Lkotlin/Lazy;", "j", "timeStyleBitmap", "", "Ljava/util/List;", "mListeners", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"CheckResult"})
/* loaded from: classes2.dex */
public final class veo {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int i = 8;

    @NotNull
    public static final Map<String, veo> j = new LinkedHashMap();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String macAddress;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean deleting;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean creating;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean transferring;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Bitmap backBitmap;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy timeStyleBitmap;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final List<hjo> mListeners;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/veo$a;", "", "<init>", "()V", "", "macAddress", "Lcom/oplus/aiunit/vision/veo;", "b", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/veo;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "TAG", "Ljava/lang/String;", "", "repositoryPool", "Ljava/util/Map;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.veo$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized void a(@NotNull String macAddress) {
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            veo.j.remove(macAddress);
        }

        @NotNull
        public final synchronized veo b(@NotNull String macAddress) {
            Object obj;
            try {
                Intrinsics.checkNotNullParameter(macAddress, "macAddress");
                if (!veo.j.containsKey(macAddress)) {
                    veo.j.put(macAddress, new veo(macAddress));
                }
                obj = veo.j.get(macAddress);
                Intrinsics.checkNotNull(obj);
            } catch (Throwable th) {
                throw th;
            }
            return (veo) obj;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/oplus/aiunit/vision/veo$b", "Lcom/oplus/aiunit/vision/bed;", "", "Lio/reactivex/rxjava3/disposables/a;", "dispose", "", "onSubscribe", "(Lio/reactivex/rxjava3/disposables/a;)V", "progress", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "onComplete", "()V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements bed<Integer> {
        public final /* synthetic */ String j;
        public final /* synthetic */ u51 k;
        public final /* synthetic */ String l;
        public final /* synthetic */ String m;

        public b(String str, u51 u51Var, String str2, String str3) {
            this.j = str;
            this.k = u51Var;
            this.l = str2;
            this.m = str3;
        }

        public void a(int progress) {
            Iterator it = veo.this.mListeners.iterator();
            while (it.hasNext()) {
                ((hjo) it.next()).onProgress(progress);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() throws Throwable {
            new File(this.m).renameTo(new File(this.k.n().N(this.l)));
            qio qioVar = qio.a;
            u51 u51Var = this.k;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strSubstring = StringsKt.replace$default(string, "-", "", false, 4, (Object) null).substring(0, 16);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strG = qioVar.g(u51Var, strSubstring);
            in1.K(in1.v(veo.this.getBackBitmap(), veo.this.j()), strG);
            dc4 dc4Var = new dc4();
            u51 u51Var2 = this.k;
            String str = this.l;
            String str2 = this.j;
            dc4Var.a = u51Var2.i();
            dc4Var.b = str;
            dc4Var.h = 8;
            dc4Var.d = strG;
            dc4Var.c = str2;
            dc4Var.f = true;
            dc4Var.g = CreationDatabase.g().f().k() - 1;
            CreationDatabase.g().f().o(dc4Var);
            veo.this.f(this.l, this.k);
            veo.this.q(this.k);
            veo.this.r(false);
            Iterator it = veo.this.mListeners.iterator();
            while (it.hasNext()) {
                ((hjo) it.next()).onComplete();
            }
            veo.this.n();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            hp7.h(this.j);
            veo.this.r(false);
            Iterator it = veo.this.mListeners.iterator();
            while (it.hasNext()) {
                ((hjo) it.next()).onError(e);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public /* bridge */ /* synthetic */ void onNext(Integer num) {
            a(num.intValue());
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a dispose) {
            Intrinsics.checkNotNullParameter(dispose, "dispose");
        }
    }

    public veo(@NotNull String macAddress) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        this.macAddress = macAddress;
        this.timeStyleBitmap = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ueo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return veo.t(this.i);
            }
        });
        this.mListeners = new ArrayList();
    }

    public static final Bitmap t(veo veoVar) {
        Map<String, int[]> mapB = onp.l().k(veoVar.macAddress).f().a().b();
        Resources resources = jf8.a().getResources();
        int[] iArr = mapB.get(MimeTypes.BASE_TYPE_VIDEO);
        Intrinsics.checkNotNull(iArr);
        return BitmapFactory.decodeResource(resources, iArr[0]);
    }

    public final void e(@NotNull hjo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.mListeners.contains(listener)) {
            return;
        }
        synchronized (this.mListeners) {
            this.mListeners.add(listener);
        }
    }

    public final void f(String styleUniqueId, u51 dataManager) {
        List<dc4> listW = CreationDatabase.g().f().w(8, this.macAddress);
        if (listW.isEmpty()) {
            hnp.g("VideoCustomRepository", "deleteResourceExcept with record list is empty");
            return;
        }
        for (dc4 dc4Var : listW) {
            if (!TextUtils.equals(styleUniqueId, dc4Var.b)) {
                if (TextUtils.equals("ow3DefaultVideoStyle0", dc4Var.b)) {
                    dc4Var.j = true;
                    CreationDatabase.g().f().m(dc4Var);
                } else {
                    hp7.i(new File(dataManager.n().N(dc4Var.b)));
                    hp7.h(dataManager.n().O(dc4Var.b));
                    hp7.h(dc4Var.d);
                    CreationDatabase.g().f().p(dc4Var);
                }
            }
        }
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final Bitmap getBackBitmap() {
        return this.backBitmap;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getCreating() {
        return this.creating;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getDeleting() {
        return this.deleting;
    }

    @NotNull
    public final Bitmap j() {
        Object value = this.timeStyleBitmap.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Bitmap) value;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getTransferring() {
        return this.transferring;
    }

    public final void l() {
        this.creating = true;
    }

    public final void m(@NotNull String tempFilePath) {
        Intrinsics.checkNotNullParameter(tempFilePath, "tempFilePath");
        if (!this.deleting) {
            this.deleting = !this.creating;
        }
        if (this.creating) {
            hp7.i(new File(tempFilePath));
            hnp.a("VideoCustomRepository", "delete temp dir: " + tempFilePath);
            this.creating = false;
        }
    }

    public final void n() {
        if (this.transferring) {
            hnp.a("VideoCustomRepository", "[onDestroy]--> transferring, return");
        } else {
            INSTANCE.a(this.macAddress);
        }
    }

    public final void o(@NotNull hjo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.mListeners.contains(listener)) {
            synchronized (this.mListeners) {
                this.mListeners.remove(listener);
            }
        }
    }

    public final void p(@Nullable Bitmap bitmap) {
        this.backBitmap = bitmap;
    }

    public final void q(@NotNull u51 dataManager) {
        BaseWatchFaceBean next;
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Iterator<BaseWatchFaceBean> it = dataManager.k().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (TextUtils.equals(next.getWfUnique(), dataManager.e().getVideoWfUnique())) {
                    break;
                }
            }
        }
        if (next == null) {
            hnp.g("VideoCustomRepository", "[setCurrent] not find video watch face and return.");
            return;
        }
        WatchFace companionWatchFace = next.getCompanionWatchFace();
        x71 x71VarJ = dataManager.j();
        Intrinsics.checkNotNull(x71VarJ, "null cannot be cast to non-null type com.heytap.health.watch.watchface.datamanager.wearos4.WearOs4EventHelper");
        y4p y4pVar = (y4p) x71VarJ;
        if (next.isUniversal()) {
            Intrinsics.checkNotNull(companionWatchFace, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace");
            y4pVar.l((FavoriteWatchFace) companionWatchFace);
        } else {
            Intrinsics.checkNotNull(companionWatchFace);
            y4pVar.a(companionWatchFace);
        }
    }

    public final void r(boolean z) {
        this.transferring = z;
    }

    public final void s(@NotNull String uniqueId, @NotNull u51 dataManager) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strReplace$default = StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
        String strO = dataManager.n().O(strReplace$default);
        String strM = dataManager.n().M();
        zrd.y(strM, strO);
        rlp.l().C("WF://smallVideo", strO).subscribe(new b(strO, dataManager, strReplace$default, strM));
    }
}
