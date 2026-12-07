package com.google.android.apps.wear.referencecompanion.common.datastore;

import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes.dex */
public interface PreferencesOrBuilder extends MessageLiteOrBuilder {
    DevicePendingSetup getDevicePendingSetup();

    DndSync getDndSync();

    boolean hasDevicePendingSetup();

    boolean hasDndSync();
}
