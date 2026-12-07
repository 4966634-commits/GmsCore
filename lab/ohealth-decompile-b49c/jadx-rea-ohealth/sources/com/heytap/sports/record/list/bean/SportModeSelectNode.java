package com.heytap.sports.record.list.bean;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import com.platform.account.webview.constant.Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0014\u001a\u00020\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u0003J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0000J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/heytap/sports/record/list/bean/SportModeSelectNode;", "Ljava/io/Serializable;", "type", "", "name", "", Constants.JS_VIP_NEXT_BTN_PRESS, "inner", "<init>", "(ILjava/lang/String;Lcom/heytap/sports/record/list/bean/SportModeSelectNode;Lcom/heytap/sports/record/list/bean/SportModeSelectNode;)V", "getType", "()I", "getName", "()Ljava/lang/String;", "getNext", "()Lcom/heytap/sports/record/list/bean/SportModeSelectNode;", "setNext", "(Lcom/heytap/sports/record/list/bean/SportModeSelectNode;)V", "getInner", "setInner", "getSize", "getNodeByPosition", "index", "addNodeToEnd", "", "node", "findNode", "findCurrentLevelNode", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportModeSelectNode implements Serializable {
    public static final int $stable = 8;

    @Nullable
    private SportModeSelectNode inner;

    @NotNull
    private final String name;

    @Nullable
    private SportModeSelectNode next;
    private final int type;

    public SportModeSelectNode(int i, @NotNull String name, @Nullable SportModeSelectNode sportModeSelectNode, @Nullable SportModeSelectNode sportModeSelectNode2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.type = i;
        this.name = name;
        this.next = sportModeSelectNode;
        this.inner = sportModeSelectNode2;
    }

    public final void addNodeToEnd(@NotNull SportModeSelectNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        SportModeSelectNode sportModeSelectNode = this.next;
        if (sportModeSelectNode == null) {
            this.next = node;
        } else {
            Intrinsics.checkNotNull(sportModeSelectNode);
            sportModeSelectNode.addNodeToEnd(node);
        }
    }

    @Nullable
    public final SportModeSelectNode findCurrentLevelNode(int type) {
        if (this.type != type) {
            SportModeSelectNode sportModeSelectNode = this.inner;
            if ((sportModeSelectNode != null ? sportModeSelectNode.findNode(type) : null) == null) {
                SportModeSelectNode sportModeSelectNode2 = this.next;
                if (sportModeSelectNode2 != null) {
                    return sportModeSelectNode2.findCurrentLevelNode(type);
                }
                return null;
            }
        }
        return this;
    }

    @Nullable
    public final SportModeSelectNode findNode(int type) {
        SportModeSelectNode sportModeSelectNodeFindNode;
        if (this.type == type) {
            return this;
        }
        SportModeSelectNode sportModeSelectNode = this.inner;
        if (sportModeSelectNode != null && (sportModeSelectNodeFindNode = sportModeSelectNode.findNode(type)) != null) {
            return sportModeSelectNodeFindNode;
        }
        SportModeSelectNode sportModeSelectNode2 = this.next;
        if (sportModeSelectNode2 != null) {
            return sportModeSelectNode2.findNode(type);
        }
        return null;
    }

    @Nullable
    public final SportModeSelectNode getInner() {
        return this.inner;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final SportModeSelectNode getNext() {
        return this.next;
    }

    @Nullable
    public final SportModeSelectNode getNodeByPosition(int index) {
        if (index <= 0) {
            return this;
        }
        SportModeSelectNode sportModeSelectNode = this.next;
        if (sportModeSelectNode != null) {
            return sportModeSelectNode.getNodeByPosition(index - 1);
        }
        return null;
    }

    public final int getSize() {
        SportModeSelectNode sportModeSelectNode = this.next;
        return (sportModeSelectNode != null ? sportModeSelectNode.getSize() : 0) + 1;
    }

    public final int getType() {
        return this.type;
    }

    public final void setInner(@Nullable SportModeSelectNode sportModeSelectNode) {
        this.inner = sportModeSelectNode;
    }

    public final void setNext(@Nullable SportModeSelectNode sportModeSelectNode) {
        this.next = sportModeSelectNode;
    }

    public /* synthetic */ SportModeSelectNode(int i, String str, SportModeSelectNode sportModeSelectNode, SportModeSelectNode sportModeSelectNode2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? null : sportModeSelectNode, (i2 & 8) != 0 ? null : sportModeSelectNode2);
    }
}
