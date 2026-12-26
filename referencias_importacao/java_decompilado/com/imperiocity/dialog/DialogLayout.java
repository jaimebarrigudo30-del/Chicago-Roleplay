package com.imperiocity.dialog;

import android.app.Activity;
import android.graphics.Point;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.samp.mobile.game.ui.dialog.DialogAdapter;
import com.samp.mobile.game.ui.dialog.DialogManager;

/* loaded from: classes47.dex */
public final class DialogLayout {
    public static void configure(DialogManager dialogManager) {
        int paddingBottom;
        int i;
        try {
            ConstraintLayout constraintLayout = dialogManager.mMainLayout;
            Activity activity = (Activity) constraintLayout.getContext();
            Point point = new Point();
            activity.getWindowManager().getDefaultDisplay().getSize(point);
            int width = constraintLayout.getRootView().getWidth();
            int height = constraintLayout.getRootView().getHeight();
            if (width <= 0 || height <= 0) {
                width = Math.max(point.x, point.y);
                height = Math.min(point.x, point.y);
            }
            if (width > 0 && height > 0) {
                View viewFind = find(constraintLayout, "dialog");
                int i2 = dialogManager.mDialogStyle;
                boolean z = i2 == 2 || i2 == 4 || i2 == 5;
                if (viewFind != null && dialogManager.mDialogBody != null) {
                    ViewGroup.LayoutParams layoutParams = viewFind.getLayoutParams();
                    ViewGroup.LayoutParams layoutParams2 = dialogManager.mDialogBody.getLayoutParams();
                    if (z && (layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams2 instanceof ConstraintLayout.LayoutParams)) {
                        layoutParams.width = (int) (width * 0.46f);
                        layoutParams2.width = 0;
                        viewFind.setMinimumWidth(0);
                        dialogManager.mDialogBody.setMinimumWidth(0);
                        viewFind.setLayoutParams(layoutParams);
                        dialogManager.mDialogBody.setLayoutParams(layoutParams2);
                    } else if (!z) {
                        layoutParams.width = -2;
                        layoutParams2.width = -2;
                        float f = width;
                        viewFind.setMinimumWidth((int) (0.38f * f));
                        dialogManager.mDialogBody.setMinimumWidth((int) (f * 0.31f));
                        viewFind.setLayoutParams(layoutParams);
                        dialogManager.mDialogBody.setLayoutParams(layoutParams2);
                    }
                }
                dialogManager.mDialogListRecycler.setVerticalScrollBarEnabled(true);
                dialogManager.mDialogListRecycler.setScrollbarFadingEnabled(false);
                dialogManager.mDialogListRecycler.setScrollBarSize(Math.max(3, (int) (height * 0.013f)));
                dialogManager.mDialogListRecycler.setScrollBarStyle(16777216);
                if (z) {
                    View mView = ((DialogAdapter.ViewHolder) dialogManager.mListAdapter.onCreateViewHolder(dialogManager.mDialogListRecycler, 0)).getMView();
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                    mView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredHeight = mView.getMeasuredHeight();
                    if (i2 == 5) {
                        View viewFind2 = find(constraintLayout, "dialog_tablist_row");
                        if (viewFind2 != null) {
                            viewFind2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                            paddingBottom = viewFind2.getMeasuredHeight();
                        } else {
                            paddingBottom = 0;
                        }
                        if (paddingBottom <= 0 && dialogManager.mDialogTabField[0] != null) {
                            TextView textView = dialogManager.mDialogTabField[0];
                            paddingBottom = textView.getPaddingBottom() + textView.getLineHeight() + textView.getPaddingTop();
                        }
                    } else {
                        paddingBottom = 0;
                    }
                    ViewGroup.LayoutParams layoutParams3 = dialogManager.mDialogListRecycler.getLayoutParams();
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                        i = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    } else {
                        i = 0;
                    }
                    int iListHeight = listHeight(measuredHeight, dialogManager.mListAdapter.getItemCount(), paddingBottom, i, height);
                    if (iListHeight <= 0) {
                        return;
                    }
                    View view = dialogManager.mDialogListLayout;
                    ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                    if (layoutParams4 instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams4;
                        layoutParams5.matchConstraintMinHeight = 0;
                        layoutParams5.matchConstraintMaxHeight = 0;
                    }
                    layoutParams4.height = iListHeight;
                    view.setLayoutParams(layoutParams4);
                }
            }
        } catch (RuntimeException e) {
            Log.w("ImperioDialog", "Layout ajustado indisponível; usando layout anterior", e);
        }
    }

    private static View find(View view, String str) {
        int identifier = view.getResources().getIdentifier(str, "id", view.getContext().getPackageName());
        if (identifier == 0) {
            return null;
        }
        return view.findViewById(identifier);
    }

    public static int listHeight(int i, int i2, int i3, int i4, int i5) {
        if (i <= 0 || i5 <= 0) {
            return 0;
        }
        return (int) Math.max(1L, Math.min((i * Math.max(1, Math.min(6, i2))) + Math.max(0, i3) + Math.max(0, i4), (int) (i5 * 0.5f)));
    }
}
