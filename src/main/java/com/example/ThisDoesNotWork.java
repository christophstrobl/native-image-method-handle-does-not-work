package com.example;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;

public class ThisDoesNotWork {

	public static void main(String[] args) throws Throwable {

		MethodHandles.Lookup lookup = MethodHandles.lookup();
		Field activeField = TestEntity.class.getDeclaredField("active");
		activeField.setAccessible(true);
		MethodHandle $active_fieldSetter = lookup.unreflectSetter(activeField);

		TestEntity testEntity = new TestEntity();

		System.out.println("expecting things to work");
		$active_fieldSetter.invoke(testEntity, Boolean.TRUE);
		System.out.println("active set to: " + testEntity.isActive());
	}
}
