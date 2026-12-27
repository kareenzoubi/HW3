package il.ac.tau.cs.software1.core;

import java.util.List;
import java.util.ArrayList;
/*
 * Static helper methods that work on lists of game objects
 * (in the same way that java.util.Collections works on collections).
 */
public class GameObjects {

	public static <T extends GameObject> List<T> findAll(
			List<? extends GameObject> objects, Class<T> type) {
		List<T> result = new ArrayList<>();
		for (GameObject obj : objects) {
			if (type.isInstance(obj)) {
				result.add(type.cast(obj));
			}
		}
		return result;
	}
}
