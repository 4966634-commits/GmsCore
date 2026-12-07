package com.oplus.aiunit.core.service;

import android.content.Context;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.data.ServiceType;
import com.oplus.aiunit.vision.cp5;
import com.oplus.aiunit.vision.jx3;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 )2\u00020\u0001:\u0001)J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0012\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000fH&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH&¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b(\u0010$¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/core/service/IServiceManager;", "", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/jx3;", "callback", "Lcom/oplus/aiunit/core/data/ServiceType;", "type", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/jx3;Lcom/oplus/aiunit/core/data/ServiceType;)V", "Lcom/oplus/aiunit/core/ConfigPackage;", "configPackage", "", "detectName", "Lcom/oplus/aiunit/vision/cp5;", "detectStateCallback", "", "e", "(Lcom/oplus/aiunit/core/ConfigPackage;Ljava/lang/String;Lcom/oplus/aiunit/vision/cp5;)I", "configUuid", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;)I", "Lcom/oplus/aiunit/core/FramePackage;", "framePackage", "g", "(Lcom/oplus/aiunit/core/FramePackage;Ljava/lang/String;)I", "b", "(Lcom/oplus/aiunit/vision/jx3;)V", "name", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/cp5;)Z", "isConnected", "()Z", "d", "(Ljava/lang/String;)Z", "Landroid/os/Bundle;", "c", "(Ljava/lang/String;)Landroid/os/Bundle;", "f", "Companion", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface IServiceManager {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/core/service/IServiceManager$Companion;", "", "<init>", "()V", "Lcom/oplus/aiunit/core/service/IServiceManager;", "b", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/core/service/IServiceManager;", "getInstance$annotations", "instance", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Lazy<ServiceManager> instance = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ServiceManager>() { // from class: com.oplus.aiunit.core.service.IServiceManager$Companion$instance$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ServiceManager invoke() {
                return new ServiceManager();
            }
        });

        @NotNull
        public final IServiceManager a() {
            return instance.getValue();
        }
    }

    @NotNull
    static IServiceManager getInstance() {
        return INSTANCE.a();
    }

    void a(@NotNull Context context, @Nullable jx3 callback, @NotNull ServiceType type);

    void b(@NotNull jx3 callback);

    @Nullable
    Bundle c(@NotNull String detectName);

    boolean d(@NotNull String detectName);

    int e(@Nullable ConfigPackage configPackage, @NotNull String detectName, @Nullable cp5 detectStateCallback);

    boolean f(@NotNull String detectName);

    int g(@Nullable FramePackage framePackage, @NotNull String detectName);

    boolean h(@NotNull String name, @NotNull cp5 callback);

    int i(@Nullable String configUuid, @NotNull String detectName);

    boolean isConnected();
}
