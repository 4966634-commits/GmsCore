package com.heytap.health.connect.rawapi.impl.listener;

import android.util.ArraySet;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.cl1;
import java.io.PrintWriter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/connect/rawapi/impl/listener/a;", "Lcom/heytap/health/connect/rawapi/impl/listener/LM5WearOs;", "<init>", "()V", "Lcom/oplus/aiunit/vision/cl1$a;", "listener", "", "S1", "(Lcom/oplus/aiunit/vision/cl1$a;)V", "Ljava/io/PrintWriter;", "writer", "", "", "param", "dumpWithParam", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", "Landroid/util/ArraySet;", ExifInterface.LONGITUDE_EAST, "Landroid/util/ArraySet;", "mBinderDiedCallbackHolder", UserInfo.SEX_FEMALE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public class a extends LM5WearOs {

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final ArraySet<cl1.a> mBinderDiedCallbackHolder = new ArraySet<>();

    public final void S1(@NotNull cl1.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mBinderDiedCallbackHolder.add(listener);
    }

    @Override // com.heytap.health.connect.rawapi.impl.listener.LM5WearOs, com.heytap.health.connect.rawapi.impl.listener.LM4File, com.heytap.health.connect.rawapi.impl.listener.LM3Message, com.heytap.health.connect.rawapi.impl.listener.LM2Node, com.heytap.health.connect.rawapi.impl.listener.LM1RunMode, com.heytap.health.connect.rawapi.impl.listener.LM0Heytap, com.oplus.health.apiprovider.ClientManager.b
    public void dumpWithParam(@NotNull PrintWriter writer, @Nullable String[] param) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        super.dumpWithParam(writer, param);
    }
}
