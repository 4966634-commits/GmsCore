package com.oplus.pantaconnect.fusionservice;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;
import com.oplus.pantaconnect.fusionservice.ContentProviderConfig;

/* loaded from: classes12.dex */
public interface ContentProviderConfigOrBuilder extends MessageOrBuilder {
    CpCallConfig getCallConfig();

    CpCallConfigOrBuilder getCallConfigOrBuilder();

    CpDeleteConfig getDeleteConfig();

    CpDeleteConfigOrBuilder getDeleteConfigOrBuilder();

    CpInsertConfig getInsertConfig();

    CpInsertConfigOrBuilder getInsertConfigOrBuilder();

    ContentProviderConfig.OperationCase getOperationCase();

    CpQueryConfig getQueryConfig();

    CpQueryConfigOrBuilder getQueryConfigOrBuilder();

    CpUpdateConfig getUpdateConfig();

    CpUpdateConfigOrBuilder getUpdateConfigOrBuilder();

    String getUri();

    ByteString getUriBytes();

    boolean hasCallConfig();

    boolean hasDeleteConfig();

    boolean hasInsertConfig();

    boolean hasQueryConfig();

    boolean hasUpdateConfig();
}
