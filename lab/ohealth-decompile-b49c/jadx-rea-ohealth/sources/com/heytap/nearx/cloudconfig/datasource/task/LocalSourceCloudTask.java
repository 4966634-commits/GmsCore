package com.heytap.nearx.cloudconfig.datasource.task;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.datasource.DirConfig;
import com.heytap.nearx.cloudconfig.datasource.task.LocalSourceCloudTask$logic$2;
import com.oplus.aiunit.vision.ConfigData;
import com.oplus.aiunit.vision.ConfigTrace;
import com.oplus.aiunit.vision.SourceDownRet;
import com.oplus.aiunit.vision.bfd;
import com.oplus.aiunit.vision.bvh;
import com.oplus.aiunit.vision.imf;
import com.oplus.aiunit.vision.ur9;
import com.oplus.aiunit.vision.x22;
import com.oplus.aiunit.vision.y22;
import com.oplus.aiunit.vision.zp9;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\n*\u0001\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/task/LocalSourceCloudTask;", "Lcom/oplus/aiunit/vision/zp9;", "Ljava/io/InputStream;", "Lcom/oplus/aiunit/vision/cuj;", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "dirConfig", "inputStream", "", "publicKey", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/lr3;", "newTrace", "<init>", "(Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;Ljava/io/InputStream;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "c", "()Lcom/oplus/aiunit/vision/cuj;", "e", "b", "(Ljava/io/InputStream;)Lcom/oplus/aiunit/vision/lr3;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "configId", "com/heytap/nearx/cloudconfig/datasource/task/LocalSourceCloudTask$logic$2$a", "Lkotlin/Lazy;", "d", "()Lcom/heytap/nearx/cloudconfig/datasource/task/LocalSourceCloudTask$logic$2$a;", "logic", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "Ljava/io/InputStream;", "f", "Lkotlin/jvm/functions/Function1;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class LocalSourceCloudTask implements zp9<InputStream, SourceDownRet> {

    /* renamed from: a, reason: from kotlin metadata */
    public String configId;

    /* renamed from: b, reason: from kotlin metadata */
    public final Lazy logic;

    /* renamed from: c, reason: from kotlin metadata */
    public final DirConfig dirConfig;

    /* renamed from: d, reason: from kotlin metadata */
    public final InputStream inputStream;

    /* renamed from: e, reason: from kotlin metadata */
    public final String publicKey;

    /* renamed from: f, reason: from kotlin metadata */
    public final Function1<String, ConfigTrace> newTrace;

    /* JADX WARN: Multi-variable type inference failed */
    public LocalSourceCloudTask(@NotNull DirConfig dirConfig, @NotNull InputStream inputStream, @NotNull String publicKey, @NotNull Function1<? super String, ConfigTrace> newTrace) {
        Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
        Intrinsics.checkParameterIsNotNull(inputStream, "inputStream");
        Intrinsics.checkParameterIsNotNull(publicKey, "publicKey");
        Intrinsics.checkParameterIsNotNull(newTrace, "newTrace");
        this.dirConfig = dirConfig;
        this.inputStream = inputStream;
        this.publicKey = publicKey;
        this.newTrace = newTrace;
        this.configId = "";
        this.logic = LazyKt.lazy(new Function0<LocalSourceCloudTask$logic$2.a>() { // from class: com.heytap.nearx.cloudconfig.datasource.task.LocalSourceCloudTask$logic$2

            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"com/heytap/nearx/cloudconfig/datasource/task/LocalSourceCloudTask$logic$2$a", "Lcom/oplus/aiunit/vision/imf;", "Ljava/io/InputStream;", "Lcom/oplus/aiunit/vision/cuj;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
            public static final class a extends imf<InputStream, SourceDownRet> {
                public a(zp9 zp9Var) {
                    super(zp9Var);
                }
            }

            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final a invoke() {
                return new a(this.this$0);
            }
        });
    }

    public final ConfigTrace b(InputStream inputStream) throws IOException {
        if (inputStream != null) {
            try {
                y22 y22VarD = bfd.d(bfd.j(inputStream));
                y22VarD.readShort();
                y22VarD.readShort();
                int i = y22VarD.readInt();
                byte[] bArrV = y22VarD.V(y22VarD.readShort());
                int i2 = y22VarD.readInt();
                byte b = y22VarD.readByte();
                byte[] bArrV2 = y22VarD.V(((i - 2) - r4) - 5);
                byte[] bArrS = y22VarD.s();
                y22VarD.close();
                String str = new String(bArrV, Charsets.UTF_8);
                this.configId = str;
                if (this.dirConfig.y(str, i2)) {
                    inputStream.close();
                    return null;
                }
                int iM = DirConfig.m(this.dirConfig, this.configId, 0, 2, null);
                String strA = ur9.a.a(this.dirConfig, this.configId, iM, b, null, 8, null);
                if (iM >= i2 && new File(strA).exists()) {
                    ConfigTrace configTraceInvoke = this.newTrace.invoke(this.configId);
                    configTraceInvoke.p(b);
                    configTraceInvoke.q(iM);
                    configTraceInvoke.o(strA);
                    inputStream.close();
                    return null;
                }
                if (!bvh.a.b.a(bArrS, bArrV2, this.publicKey)) {
                    inputStream.close();
                    return null;
                }
                String strA2 = ur9.a.a(this.dirConfig, this.configId, i2, 0, "temp_config", 4, null);
                x22 x22VarC = bfd.c(bfd.g(new File(strA2)));
                x22VarC.write(bArrS);
                x22VarC.flush();
                x22VarC.close();
                ConfigTrace configTraceInvoke2 = this.newTrace.invoke(this.configId);
                ConfigTrace configTrace = configTraceInvoke2;
                configTrace.p(b);
                configTrace.q(i2);
                configTrace.o(strA2);
                configTrace.getDirConfig().z(configTrace.getConfigId(), i2);
                ConfigTrace configTrace2 = configTraceInvoke2;
                inputStream.close();
                return configTrace2;
            } catch (Exception unused) {
            } catch (Throwable th) {
                inputStream.close();
                throw th;
            }
        }
        inputStream.close();
        return null;
    }

    @NotNull
    public final SourceDownRet c() {
        return d().c();
    }

    public final LocalSourceCloudTask$logic$2.a d() {
        return (LocalSourceCloudTask$logic$2.a) this.logic.getValue();
    }

    @Override // com.oplus.aiunit.vision.zp9
    @NotNull
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public SourceDownRet a() throws IOException {
        ConfigTrace configTraceB = b(this.inputStream);
        return configTraceB == null ? new SourceDownRet(false, "", null) : new SourceDownRet(true, configTraceB.getConfigPath(), new ConfigData(configTraceB.getConfigId(), configTraceB.getConfigType(), configTraceB.getConfigVersion()));
    }
}
