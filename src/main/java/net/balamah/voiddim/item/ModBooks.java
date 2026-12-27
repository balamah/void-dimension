package net.balamah.voiddim.item;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.network.Filterable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.WrittenBookContent;

// TODO: Add books from the structures
public class ModBooks {
	public static final WrittenBookContent TEST_DIARY_CONTENT =
		new WrittenBookContent(
			Filterable.passThrough("test diary"),
			"the developer",
			0,
			getBookPages(
				"The first page",
				"Second page"
			),
			true
		);

	public static final ItemStack TEST_DIARY = createBookItemStack(TEST_DIARY_CONTENT);

	public static final List<Filterable<Component>> getBookPages(String... pages) {
		ArrayList<Filterable<Component>> outputList = new ArrayList<>();

		for (String page : pages) {
			outputList.add(Filterable.passThrough(Component.literal(page)));
		}

		return (List<Filterable<Component>>) outputList;
	}
	
	public static ItemStack createBookItemStack(WrittenBookContent content) {
		ItemStack itemStack = new ItemStack(Items.WRITTEN_BOOK);
		itemStack.set(DataComponents.WRITTEN_BOOK_CONTENT, content);

		return itemStack;
	}
}
