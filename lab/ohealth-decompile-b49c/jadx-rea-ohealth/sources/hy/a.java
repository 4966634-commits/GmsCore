package hy;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.oplus.RegionUtils;
import com.oplus.aiunit.vision.brc;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.td1;
import com.oplus.aiunit.vision.uop;
import com.oplus.aiunit.vision.v9k;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lhy/a;", "Lcom/oplus/aiunit/vision/td1;", "<init>", "()V", "", "b", "()Ljava/lang/String;", "", "Lokhttp3/Interceptor;", "d", "()Ljava/util/List;", Constants.KEY_WEB_URL, "", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Z", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class a extends td1 {
    public static final int d = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RegionUtils.AccountRegion.values().length];
            try {
                iArr[RegionUtils.AccountRegion.EU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RegionUtils.AccountRegion.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RegionUtils.AccountRegion.US.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.oplus.aiunit.vision.td1
    @NotNull
    public String b() {
        String str;
        RegionUtils.AccountRegion accountRegionB = nl0.b(v9k.a());
        if (ml0.s()) {
            int i = accountRegionB == null ? -1 : b.$EnumSwitchMapping$0[accountRegionB.ordinal()];
            str = i != 1 ? i != 2 ? i != 3 ? "https://aps-sport.health.heytapmobile.com/dial/" : "https://sport-health-us.heytapmobile.com/dial/" : "https://india-sport.health.heytapmobile.com/dial/" : "https://eu-sport.health.heytapmobile.com/dial/";
        } else {
            str = oi.b.c;
            Intrinsics.checkNotNull(str);
        }
        f2b.c("WatchfaceRetrofitProducer", "getWatchFaceApiPath | url=" + str + " accountRegion=" + accountRegionB);
        return str;
    }

    @Override // com.oplus.aiunit.vision.td1
    @NotNull
    public List<Interceptor> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new uop());
        arrayList.add(new brc());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.td1
    public boolean l(@Nullable String url) {
        f2b.c("WatchfaceRetrofitProducer", "needToken url is " + url);
        return (url == null || url.length() == 0 || !StringsKt.contains$default((CharSequence) url, (CharSequence) "/share/", false, 2, (Object) null)) ? false : true;
    }
}
