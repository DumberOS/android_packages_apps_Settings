/*
 * Copyright (C) 2026 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.settings.security.screenlock;

import static com.google.common.truth.Truth.assertThat;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;

@RunWith(RobolectricTestRunner.class)
public class DisableLockscreenTouchPreferenceControllerTest {

    private static final String TEST_KEY = "test_key";

    private ContentResolver mContentResolver;
    private DisableLockscreenTouchPreferenceController mController;

    @Before
    public void setUp() {
        Context context = RuntimeEnvironment.application;
        mContentResolver = context.getContentResolver();
        mController = new DisableLockscreenTouchPreferenceController(context, TEST_KEY);
        Settings.Secure.putString(
                mContentResolver, DisableLockscreenTouchPreferenceController.SETTING_KEY, null);
    }

    @Test
    public void isChecked_settingNotSet_defaultsToTrue() {
        assertThat(mController.isChecked()).isTrue();
    }

    @Test
    public void isChecked_settingIs0_returnsFalse() {
        Settings.Secure.putInt(
                mContentResolver, DisableLockscreenTouchPreferenceController.SETTING_KEY, 0);

        assertThat(mController.isChecked()).isFalse();
    }

    @Test
    public void setChecked_true_settingIsNot0() {
        mController.setChecked(true);

        assertThat(Settings.Secure.getInt(mContentResolver,
                DisableLockscreenTouchPreferenceController.SETTING_KEY, 0)).isNotEqualTo(0);
    }

    @Test
    public void setChecked_false_settingIs0() {
        mController.setChecked(false);

        assertThat(Settings.Secure.getInt(mContentResolver,
                DisableLockscreenTouchPreferenceController.SETTING_KEY, 0)).isEqualTo(0);
    }
}
