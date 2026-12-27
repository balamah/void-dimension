package net.balamah.voiddim.custom.trading;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.List;
import java.util.Optional;
import java.util.function.UnaryOperator;

import net.balamah.voiddim.VoidDimension;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentExactPredicate;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.network.Filterable;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.WrittenBookContent;
import net.minecraft.world.level.ItemLike;

/*
 * Unfortunately, records can't be inherited.
 * Therefore the record's code was copied from Minecraft's code
 */
public record BookItemCost(Holder<Item> item, int count, DataComponentExactPredicate components, ItemStack itemStack) {
	public static final Codec<BookItemCost> CODEC = RecordCodecBuilder.create(
		i -> i.group(
				Item.CODEC.fieldOf("id").forGetter(BookItemCost::item),
				ExtraCodecs.optionalAlwaysPresentFieldOf(ExtraCodecs.POSITIVE_INT, "count", 1).forGetter(BookItemCost::count),
				DataComponentExactPredicate.CODEC.optionalFieldOf("components", DataComponentExactPredicate.EMPTY).forGetter(BookItemCost::components)
			)
			.apply(i, BookItemCost::new)
	);
	public static final StreamCodec<RegistryFriendlyByteBuf, BookItemCost> STREAM_CODEC = StreamCodec.composite(
		Item.STREAM_CODEC, BookItemCost::item, ByteBufCodecs.VAR_INT, BookItemCost::count, DataComponentExactPredicate.STREAM_CODEC, BookItemCost::components, BookItemCost::new
	);
	public static final StreamCodec<RegistryFriendlyByteBuf, Optional<BookItemCost>> OPTIONAL_STREAM_CODEC = STREAM_CODEC.apply(ByteBufCodecs::optional);

	@SuppressWarnings("deprecation")
	public BookItemCost(final ItemStack item) {
		this(
			item.getItem().builtInRegistryHolder(),
			item.getCount(),
			DataComponentExactPredicate.someOf(
				item.getComponents(), DataComponents.WRITTEN_BOOK_CONTENT
			),
			item.copy()
		);
	}

	@SuppressWarnings("deprecation")
	public BookItemCost(final ItemLike item, final int count) {
		this(item.asItem().builtInRegistryHolder(), count, DataComponentExactPredicate.EMPTY);
	}

	public BookItemCost(
		final Holder<Item> item, final int count, final DataComponentExactPredicate components
	) {
		this(item, count, components, createStack(item, count, components));
	}

	public BookItemCost withComponents(
		final UnaryOperator<DataComponentExactPredicate.Builder> components
	) {
		return new BookItemCost(
			this.item,
			this.count,
			components.apply(DataComponentExactPredicate.builder()).build()
		);
	}

	private static ItemStack createStack(
		final Holder<Item> item, final int count, final DataComponentExactPredicate components
	) {
		return new ItemStack(item, count, components.asPatch());
	}

	public boolean test(final ItemStack itemStack) {
		ItemStack expectedItemStack = this.itemStack;
		if (!(itemStack.is(Items.WRITTEN_BOOK) || expectedItemStack.is(Items.WRITTEN_BOOK))) {
			VoidDimension.LOGGER.error("itemStack and this.item have to be book items!");

			return false;
		}

		WrittenBookContent bookContent = itemStack.get(DataComponents.WRITTEN_BOOK_CONTENT);
		if (bookContent == null) {
			return false;
		}

		WrittenBookContent expectedBookContent =
			expectedItemStack.get(DataComponents.WRITTEN_BOOK_CONTENT);

		String expectedBookAuthor = expectedBookContent.author();
		String expectedBookTitle = expectedBookContent.title().raw();
		List<Filterable<Component>> expectedBookPages = expectedBookContent.pages();
		
		return itemStack.is(this.item) && this.components.test(itemStack) &&
			bookContent.title().raw().equals(expectedBookTitle) &&
			bookContent.author().equals(expectedBookAuthor) &&
			bookContent.pages().equals(expectedBookPages);
	}
}
