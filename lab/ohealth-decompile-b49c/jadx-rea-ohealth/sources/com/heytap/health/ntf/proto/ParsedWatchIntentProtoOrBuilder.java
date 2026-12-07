package com.heytap.health.ntf.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.Map;

/* loaded from: classes10.dex */
public interface ParsedWatchIntentProtoOrBuilder extends MessageLiteOrBuilder {
    boolean containsExtras(String str);

    String getAction();

    ByteString getActionBytes();

    @Deprecated
    Map<String, String> getExtras();

    int getExtrasCount();

    Map<String, String> getExtrasMap();

    String getExtrasOrDefault(String str, String str2);

    String getExtrasOrThrow(String str);

    int getFlags();

    String getPackageName();

    ByteString getPackageNameBytes();

    int getType();
}
