package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.callback.ICommonListener;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0013J\u001d\u0010\u0019\u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H&¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/yt9;", "", "", "packageName", "", "scopeList", "", "f", "(Ljava/lang/String;Ljava/util/List;)Z", "scope", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Z", "pkgName", "Lcom/heytap/databaseengine/callback/ICommonListener;", "listener", "", "e", "(Ljava/lang/String;Lcom/heytap/databaseengine/callback/ICommonListener;)V", "d", "()Ljava/lang/String;", "g", "j", "", "packageNames", "Lcom/heytap/databaseengine/apiv3/data/DataSet$b;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "([Ljava/lang/String;)Lcom/heytap/databaseengine/apiv3/data/DataSet$b;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface yt9 {
    @NotNull
    String d();

    void e(@NotNull String pkgName, @NotNull ICommonListener listener);

    boolean f(@NotNull String packageName, @NotNull List<String> scopeList);

    @NotNull
    String g();

    boolean h(@NotNull String scope);

    @NotNull
    DataSet.b i(@NotNull String[] packageNames);

    @NotNull
    String j();
}
