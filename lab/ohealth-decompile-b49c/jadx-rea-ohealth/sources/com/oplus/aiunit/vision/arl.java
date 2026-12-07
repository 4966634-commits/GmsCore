package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/arl;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/gsl;", "defaultConfig", "b", "(Lcom/oplus/aiunit/vision/gsl;)Lcom/oplus/aiunit/vision/gsl;", "newStyleConfig", "", "c", "(Lcom/oplus/aiunit/vision/gsl;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStyleConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleConfig.kt\ncom/heytap/sports/track/data/Style\n+ 2 Expand.kt\ncom/heytap/sporthealth/blib/helper/ExpandKt\n*L\n1#1,283:1\n64#2,10:284\n*S KotlinDebug\n*F\n+ 1 StyleConfig.kt\ncom/heytap/sports/track/data/Style\n*L\n237#1:284,10\n*E\n"})
/* loaded from: classes7.dex */
public final class arl {

    @NotNull
    public static final arl a = new arl();

    public static final void d(StyleConfig styleConfig) {
        String ssoid = bm.a().getSsoid();
        String strB = ExpandKt.b(styleConfig);
        f2b.c("track_diy", "save StyleConfig: " + ssoid + " " + strB);
        nrn nrnVar = nrn.a;
        Intrinsics.checkNotNull(ssoid);
        nrnVar.b(strB, ssoid);
    }

    @NotNull
    public final StyleConfig b(@NotNull StyleConfig defaultConfig) {
        Intrinsics.checkNotNullParameter(defaultConfig, "defaultConfig");
        nrn nrnVar = nrn.a;
        String ssoid = bm.a().getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        String strA = nrnVar.a(ssoid, "");
        f2b.c("track_diy", "read StyleConfig from sp: " + strA);
        Intrinsics.checkNotNull(strA);
        Object objFromJson = null;
        try {
            if (strA.length() != 0) {
                objFromJson = new Gson().fromJson(strA, (Class<Object>) StyleConfig.class);
            }
        } catch (JsonSyntaxException e) {
            iha.c("toListObj error " + e.getMessage() + " > " + strA);
        }
        StyleConfig styleConfig = (StyleConfig) objFromJson;
        return styleConfig == null ? defaultConfig : styleConfig;
    }

    public final void c(@NotNull final StyleConfig newStyleConfig) {
        Intrinsics.checkNotNullParameter(newStyleConfig, "newStyleConfig");
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.yql
            @Override // java.lang.Runnable
            public final void run() {
                arl.d(newStyleConfig);
            }
        });
    }
}
