package tasks;

import common.Person;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/*
Далее вы увидите код, который специально написан максимально плохо.
Постарайтесь без ругани привести его в надлежащий вид
P.S. Код в целом рабочий (не везде), комментарии оставлены чтобы вам проще понять чего же хотел автор
P.P.S Здесь ваши правки необходимо прокомментировать (можно в коде, можно в PR на Github)
 */
public class Task9 {

  // поле не используется, поэтому оно не нужно

  // Костыль, эластик всегда выдает в топе "фальшивую персону".
  // Конвертируем начиная со второй
  public List<String> getNames(List<Person> persons) {
    if (persons.isEmpty()) { // вместо проверки на размер списка легче использовать isEmpty()
      return Collections.emptyList();
    }
    return persons.stream().skip(1).map(Person::firstName).collect(Collectors.toList()); // вместо удаления первого элемента просто пропускаем его в stream
  }

  // Зачем-то нужны различные имена этих же персон (без учета фальшивой разумеется)
  public Set<String> getDifferentNames(List<Person> persons) {
    return new HashSet<>(getNames(persons)); /* distinct лишний, так как имена будут и так различны из-за set,
    также можно просто создать новый HashSet вместо использования stream, поскольку так будет быстрее */
  }

  // Тут фронтовая логика, делаем за них работу - склеиваем ФИО
  public String convertPersonToString(Person person) {
    String result = "";
    if (person.secondName() != null) {
      result += person.secondName();
    }

    if (person.firstName() != null) {
      result += " " + person.firstName();
    }

    if (person.middleName() != null) {
      result += " " + person.middleName(); // здесь должен по логике быть middleName
    }
    return result.strip(); // добавил strip поскольку какая-либо из переменных может быть null и появится лишний пробел
  }

  // словарь id персоны -> ее имя
  public Map<Integer, String> getPersonNames(Collection<Person> persons) {
    Map<Integer, String> map = new HashMap<>(persons.size()); /* изменил создание HashMap, поскольку создавать массив
    с размером 1 не логично */
    for (Person person : persons) {
      map.put(person.id(), convertPersonToString(person)); /* проверка на наличие ключа лишняя, java сама проверяет
      наличие и создает новый, а по логике каждому id соответствует только один person */
    }
    return map;
  }

  // есть ли совпадающие в двух коллекциях персоны?
  public boolean hasSamePersons(Collection<Person> persons1, Collection<Person> persons2) {
    boolean has = false;
    for (Person person1 : persons1) {
      if (persons2.contains(person1)) {has = true; break;} /* убрал двойной обход и поставил break, чтобы сократить
      время поиска совпадения */
    }
    return has;
  }

  // Посчитать число четных чисел
  public long countEven(Stream<Integer> numbers) {
    return numbers.filter(num -> num % 2 == 0).count(); // убрал использование переменной, поскольку здесь это лишнее
  }

  // Загадка - объясните почему assert тут всегда верен
  // Пояснение в чем соль - мы перетасовали числа, обернули в HashSet, а toString() у него вернул их в сортированном порядке
  void listVsSet() {
    List<Integer> integers = IntStream.rangeClosed(1, 10000).boxed().collect(Collectors.toList());
    List<Integer> snapshot = new ArrayList<>(integers);
    Collections.shuffle(integers);
    Set<Integer> set = new HashSet<>(integers);
    assert snapshot.toString().equals(set.toString()); // toString() не сортирует HashSet, поэтому assert не всегда верен
  }
}
