/*
 * KavaRef - A modernizing Java Reflection with Kotlin.
 * Copyright (C) 2019 HighCapable
 * https://github.com/HighCapable/KavaRef
 *
 * Apache License Version 2.0
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * This file is created by luckyzyx on 2026/12/1.
 */

package com.highcapable.kavaref.demo

import com.highcapable.kavaref.KavaRef.Companion.resolve
import com.highcapable.kavaref.condition.base.MemberCondition
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class OptionalScopeRestoreTest {

    @Test
    fun orNullRestoresThrowingMode() {
        val scope = OptionalScopeRestoreTest::class.resolve()
        assertEquals(MemberCondition.Configuration.Optional.NO, scope.configuration.optional)
        assertNull(scope.firstMethodOrNull { name = "noSuchMethodHere" })
        assertEquals(MemberCondition.Configuration.Optional.NO, scope.configuration.optional)
        val error = runCatching { scope.firstMethod { name = "noSuchMethodHere" } }.exceptionOrNull()
        assertEquals(NoSuchMethodException::class.java, error?.javaClass)
    }

    @Test
    fun orNullKeepsExplicitSilentMode() {
        val scope = OptionalScopeRestoreTest::class.resolve().optional(silent = true)
        assertNull(scope.firstFieldOrNull { name = "noSuchFieldHere" })
        assertEquals(MemberCondition.Configuration.Optional.SILENT, scope.configuration.optional)
        assertTrue(scope.field { name = "noSuchFieldHere" }.isEmpty())
    }

    @Test
    fun orNullKeepsExplicitNoticeMode() {
        val scope = OptionalScopeRestoreTest::class.resolve().optional()
        assertEquals(MemberCondition.Configuration.Optional.NOTICE, scope.configuration.optional)
        assertNull(scope.firstConstructorOrNull { parameterCount = 99 })
        assertEquals(MemberCondition.Configuration.Optional.NOTICE, scope.configuration.optional)
        assertTrue(scope.constructor { parameterCount = 99 }.isEmpty())
    }
}