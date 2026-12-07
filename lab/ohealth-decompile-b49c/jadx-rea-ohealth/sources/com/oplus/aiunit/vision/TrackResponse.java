package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0080\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0018R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b\u0019\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010$\u001a\u0004\b\u001e\u0010%R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001f¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/ern;", "", "", "code", "", "message", "", "header", "", TtmlNode.TAG_BODY, "", "contentLength", "configs", "<init>", "(ILjava/lang/String;Ljava/util/Map;[BJLjava/util/Map;)V", "", "f", "()Z", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Ljava/lang/String;", "e", "c", "Ljava/util/Map;", "d", "()Ljava/util/Map;", "[B", "()[B", "J", "()J", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.aiunit.vision.ern, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class TrackResponse {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int code;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> header;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final byte[] body;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final long contentLength;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Map<String, Object> configs;

    public TrackResponse(int i, @NotNull String message, @NotNull Map<String, String> header, @NotNull byte[] body, long j, @NotNull Map<String, Object> configs) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(header, "header");
        Intrinsics.checkParameterIsNotNull(body, "body");
        Intrinsics.checkParameterIsNotNull(configs, "configs");
        this.code = i;
        this.message = message;
        this.header = header;
        this.body = body;
        this.contentLength = j;
        this.configs = configs;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final byte[] getBody() {
        return this.body;
    }

    /* renamed from: b, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* renamed from: c, reason: from getter */
    public final long getContentLength() {
        return this.contentLength;
    }

    @NotNull
    public final Map<String, String> d() {
        return this.header;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(TrackResponse.class, other != null ? other.getClass() : null)) {
            return false;
        }
        if (other == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.oplus.nearx.track.internal.upload.net.model.TrackResponse");
        }
        TrackResponse trackResponse = (TrackResponse) other;
        return this.code == trackResponse.code && Intrinsics.areEqual(this.message, trackResponse.message) && Intrinsics.areEqual(this.header, trackResponse.header) && Arrays.equals(this.body, trackResponse.body) && this.contentLength == trackResponse.contentLength && Intrinsics.areEqual(this.configs, trackResponse.configs);
    }

    public final boolean f() {
        return this.code == 200;
    }

    public int hashCode() {
        return (((((((((this.code * 31) + this.message.hashCode()) * 31) + this.header.hashCode()) * 31) + Arrays.hashCode(this.body)) * 31) + Long.hashCode(this.contentLength)) * 31) + this.configs.hashCode();
    }

    @NotNull
    public String toString() {
        return "TrackResponse(code=" + this.code + ", message=" + this.message + ", header=" + this.header + ", body=" + Arrays.toString(this.body) + ", contentLength=" + this.contentLength + ", configs=" + this.configs + ")";
    }
}
