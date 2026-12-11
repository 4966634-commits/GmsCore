package org.microg.gms.wearable.channel;

import android.util.Log;

import org.microg.gms.wearable.OobeSetupChannelGuard;
import org.microg.gms.wearable.diag.WearDiagnostics;
import org.microg.gms.wearable.proto.ChannelDataHeader;
import org.microg.gms.wearable.proto.ChannelDataRequest;

import java.io.IOException;

public class OnChannelDataTask extends ChannelTask {
    private static final String TAG = "OnChannelDataTask";

    private final String sourceNodeId;
    private final ChannelDataRequest dataRequest;

    public OnChannelDataTask(ChannelManager manager, String sourceNodeId,
                             ChannelDataRequest dataRequest) {
        super(manager);
        this.sourceNodeId = sourceNodeId;
        this.dataRequest = dataRequest;
    }

    @Override
    protected void execute() throws IOException, ChannelException {
        if (dataRequest.header == null) {
            Log.w(TAG, "Received data request with null header");
            return;
        }

        ChannelDataHeader header = dataRequest.header;
        int payloadSize = dataRequest.payload != null ? dataRequest.payload.size() : 0;
        Log.d(TAG, "onChannelDataReceived: channelId=" + header.channelId
                + ", size=" + payloadSize);

        ChannelStateMachine channel = channelManager.resolveChannelForPeerData(
                sourceNodeId, header.channelId, header.fromChannelOperator);

        if (channel == null) {
            Log.w(TAG, "Received data for unknown channel: " + header.channelId);
            return;
        }

        setChannel(channel);

        byte[] data = dataRequest.payload != null ?
                dataRequest.payload.toByteArray() : new byte[0];
        boolean isFinal = dataRequest.finalMessage;

        if (OobeSetupChannelGuard.isSetupChannelPath(channel.channelPath)) {
            WearDiagnostics.info("oobe_setup_channel_data_in peer=" + sourceNodeId
                    + " bytes=" + payloadSize + " final=" + isFinal);
            OobeSetupChannelGuard.get().noteSetupChannelInbound(sourceNodeId, data, isFinal);
            channelManager.onSetupChannelInbound(channel, sourceNodeId, data);
        }
        long requestId = header.requestId;

        try {
            channel.onDataReceived(data, isFinal, requestId);
        } catch (ChannelException e) {
            Log.w(TAG, "execute: onDataReceived rejected requestId=" + requestId
                    + ": " + e.getMessage());
        }
    }
}