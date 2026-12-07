package com.oplus.pantaconnect.connection;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageOrBuilder;

/* loaded from: classes12.dex */
public interface ConnectExtensionArgsOrBuilder extends MessageOrBuilder {
    boolean getAddBlacklist();

    boolean getForce();

    boolean getIsCloseAll();

    int getPid();

    String getPkg();

    ByteString getPkgBytes();
}
