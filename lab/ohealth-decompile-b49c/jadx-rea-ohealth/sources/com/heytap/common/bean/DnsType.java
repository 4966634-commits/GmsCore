package com.heytap.common.bean;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\bJ\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/common/bean/DnsType;", "", "", "text", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "()Ljava/lang/String;", "()I", "Ljava/lang/String;", "I", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "TYPE_LOCAL", "TYPE_HTTP", "TYPE_HTTP_ALLNET", "TYPE_DIRECT_IP", "common_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public enum DnsType {
    TYPE_LOCAL("local", 0),
    TYPE_HTTP("http", 1),
    TYPE_HTTP_ALLNET("http_allnet", 2),
    TYPE_DIRECT_IP("direct_ip", 3);

    private final String text;
    private final int value;

    DnsType(String str, int i) {
        this.text = str;
        this.value = i;
    }

    @NotNull
    /* renamed from: text, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: value, reason: from getter */
    public final int getValue() {
        return this.value;
    }
}
