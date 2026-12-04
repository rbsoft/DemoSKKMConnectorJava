package rbsoftskkm.ui;

import rbsoftskkm.dto.enums.MarkingPlannedStatus;
import rbsoftskkm.dto.enums.MeasureOfQuantity;

public final class EnumChoices {
    /** Пункт выпадающего списка: значение перечисления и подпись. */
    public record EnumChoice<T extends Enum<T>>(T Value, String Label) {
        @Override
        public String toString() {
            return Label + " (" + Value + ")";
        }
    }

    public static final EnumChoice<MeasureOfQuantity>[] Measures = Choices(
        new EnumChoice<>(MeasureOfQuantity.Piece, "Штука"),
        new EnumChoice<>(MeasureOfQuantity.Gram, "Грамм"),
        new EnumChoice<>(MeasureOfQuantity.Kilogram, "Килограмм"),
        new EnumChoice<>(MeasureOfQuantity.Tonne, "Тонна"),
        new EnumChoice<>(MeasureOfQuantity.Centimeter, "Сантиметр"),
        new EnumChoice<>(MeasureOfQuantity.Decimeter, "Дециметр"),
        new EnumChoice<>(MeasureOfQuantity.Meter, "Метр"),
        new EnumChoice<>(MeasureOfQuantity.SquareCentimeter, "Кв. сантиметр"),
        new EnumChoice<>(MeasureOfQuantity.SquareDecimeter, "Кв. дециметр"),
        new EnumChoice<>(MeasureOfQuantity.SquareMeter, "Кв. метр"),
        new EnumChoice<>(MeasureOfQuantity.Milliliter, "Миллилитр"),
        new EnumChoice<>(MeasureOfQuantity.Liter, "Литр"),
        new EnumChoice<>(MeasureOfQuantity.CubicMeter, "Куб. метр"),
        new EnumChoice<>(MeasureOfQuantity.KilowattHour, "Киловатт-час"),
        new EnumChoice<>(MeasureOfQuantity.Gigacalorie, "Гигакалория"),
        new EnumChoice<>(MeasureOfQuantity.Day, "Сутки"),
        new EnumChoice<>(MeasureOfQuantity.Hour, "Час"),
        new EnumChoice<>(MeasureOfQuantity.Minute, "Минута"),
        new EnumChoice<>(MeasureOfQuantity.Second, "Секунда"),
        new EnumChoice<>(MeasureOfQuantity.Kilobyte, "Килобайт"),
        new EnumChoice<>(MeasureOfQuantity.Megabyte, "Мегабайт"),
        new EnumChoice<>(MeasureOfQuantity.Gigabyte, "Гигабайт"),
        new EnumChoice<>(MeasureOfQuantity.Terabyte, "Терабайт"),
        new EnumChoice<>(MeasureOfQuantity.Other, "Иная единица"));

    public static final EnumChoice<MarkingPlannedStatus>[] PlannedStatuses = Choices(
        new EnumChoice<>(MarkingPlannedStatus.Sold, "Реализован"),
        new EnumChoice<>(MarkingPlannedStatus.InSale, "Мерный товар в реализации"),
        new EnumChoice<>(MarkingPlannedStatus.Returned, "Возвращён"),
        new EnumChoice<>(MarkingPlannedStatus.PartiallyReturned, "Часть товара возвращена"),
        new EnumChoice<>(MarkingPlannedStatus.Unchanged, "Статус не изменился"),
        new EnumChoice<>(MarkingPlannedStatus.NotSpecified, "Не задан"));

    private EnumChoices() {
    }

    @SafeVarargs
    @SuppressWarnings("varargs")
    private static <T extends Enum<T>> EnumChoice<T>[] Choices(EnumChoice<T>... items) {
        return items;
    }
}
