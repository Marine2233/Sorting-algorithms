package generics.serviceSearch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**Создать универсальный сервис поиска объекта в списке.
 Сервис должен уметь проверять, есть ли объект в списке.
 Он должен работать с разными типами:
 строками;
 числами;
 пользователями.
 Для пользовательских объектов поиск должен работать через equals() .
 Что должно быть реализовано
 Нужно создать generic-класс или generic-метод поиска.
 Он должен принимать список объектов и объект, который нужно найти.
 Возвращать должен true или false .
 */
public class ServiceSearch{
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Java","Python","C#","C++");
        System.out.println(searchElement(list,"Java"));
        System.out.println(searchElement(list,"SF"));
    }

    public static <T>boolean searchElement(List<T> elements, T el){
       return elements.stream().anyMatch(element-> element.equals(el)
       );
    }
}
