package com.cloud.sdk.cloudstorage.http;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.x22;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/cloud/sdk/cloudstorage/http/ChecksumBody;", "Lokhttp3/RequestBody;", "<init>", "()V", "", DBTableConstants.PhysicalFitnessTable.CHECKSUM, "", "alignChecksum", "(J)Ljava/lang/String;", "contentLength", "()J", "Lokhttp3/MediaType;", "contentType", "()Lokhttp3/MediaType;", "Lcom/oplus/aiunit/vision/x22;", "sink", "", "writeTo", "(Lcom/oplus/aiunit/vision/x22;)V", "setCheckSum", "(J)V", "<set-?>", "fileCrcValue", "Ljava/lang/String;", "getFileCrcValue", "()Ljava/lang/String;", "", "", "contentMap", "Ljava/util/Map;", "Lcom/google/gson/Gson;", "gson$delegate", "Lkotlin/Lazy;", "getGson", "()Lcom/google/gson/Gson;", "gson", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes9.dex */
public final class ChecksumBody extends RequestBody {
    private final Map<String, Object> contentMap;

    @NotNull
    private String fileCrcValue = String.valueOf(Long.MAX_VALUE);

    /* renamed from: gson$delegate, reason: from kotlin metadata */
    private final Lazy gson;

    public ChecksumBody() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.contentMap = linkedHashMap;
        this.gson = LazyKt.lazy(new Function0<Gson>() { // from class: com.cloud.sdk.cloudstorage.http.ChecksumBody$gson$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Gson invoke() {
                return new Gson();
            }
        });
        linkedHashMap.put(HttpHeaders.CLOUD_KEY_HEADER_CRC32, this.fileCrcValue);
    }

    private final String alignChecksum(long checksum) {
        String strValueOf = String.valueOf(checksum);
        int length = String.valueOf(Long.MAX_VALUE).length() - strValueOf.length();
        StringBuilder sb = new StringBuilder();
        int i = 1;
        if (1 <= length) {
            while (true) {
                sb.append("0");
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        sb.append(strValueOf);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "preSb.append(checksumStr).toString()");
        return string;
    }

    private final Gson getGson() {
        return (Gson) this.gson.getValue();
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return getGson().toJson(this.contentMap, Map.class).length();
    }

    @Override // okhttp3.RequestBody
    @Nullable
    /* renamed from: contentType */
    public MediaType getContentType() {
        return MediaType.INSTANCE.parse(FileSyncModel.JsonMime);
    }

    @NotNull
    public final String getFileCrcValue() {
        return this.fileCrcValue;
    }

    public final void setCheckSum(long checksum) {
        String strAlignChecksum = alignChecksum(checksum);
        this.fileCrcValue = strAlignChecksum;
        this.contentMap.put(HttpHeaders.CLOUD_KEY_HEADER_CRC32, strAlignChecksum);
    }

    @Override // okhttp3.RequestBody
    public void writeTo(@NotNull x22 sink) throws JsonIOException, IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        String json = getGson().toJson(this.contentMap, Map.class);
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(contentMap, Map::class.java)");
        Charset charset = Charsets.UTF_8;
        if (json == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = json.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
        sink.write(bytes);
    }
}
