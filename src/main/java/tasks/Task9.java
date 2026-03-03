package tasks;

import common.Person;

import java.util.*;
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
    return persons.stream()
            .skip(1)
            .map(Person::firstName)
            .collect(Collectors.toList()); /* проверка на пустоту списка не целесообразна, вместо удаления первого
            элемента просто пропускаем его в stream */
  }

  // Зачем-то нужны различные имена этих же персон (без учета фальшивой разумеется)
  public Set<String> getDifferentNames(List<Person> persons) {
    return new HashSet<>(getNames(persons)); /* distinct лишний, так как имена будут и так различны из-за set,
    также можно просто создать новый HashSet вместо использования stream, поскольку так будет быстрее */
  }

  // Тут фронтовая логика, делаем за них работу - склеиваем ФИО
  public String convertPersonToString(Person person) {
    return Stream.of(person.secondName(), person.firstName(), person.middleName())
            .filter(Objects::nonNull)
            .map(String::strip)
            .collect(Collectors.joining(" ")); /* сделал через stream, отфильтровал от null, удалил лишние
            пробелы, склеил через пробел */
  }

  // словарь id персоны -> ее имя
  public Map<Integer, String> getPersonNames(Collection<Person> persons) {
    return persons.stream()
            .collect(Collectors
                    .toMap(Person::id, this::convertPersonToString, (old, copy) -> old)
            ); // сделал через stream, при одинаковых персонах выбирается первая
  }

  // есть ли совпадающие в двух коллекциях персоны?
  public boolean hasSamePersons(Collection<Person> persons1, Collection<Person> persons2) {
    for (Person person1 : persons1) {
      if (persons2.contains(person1)) {return true;} /* сделал проверку через contains и сразу return true, чтобы сократить
      время поиска совпадения с O(n*m) до O(1) в лучшем случае, когда совпадение в начале, и O(n*m) в худшем, повлиял
      ранний выход из алгоритма при нахождении совпадения*/
    }
    return false;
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
    assert snapshot.toString().equals(set.toString()); /* toString() не сортирует HashSet. Для int хэш равен значению,
    HashSet создает бакеты с хэшем, в данном случае хэши будут равны значениям, которые должны быть в бакетах, так как
    значения - int, также размер сета будет 2^14 = 16384. Индекс каждого бакета считается как хэш & (размер сета - 1),
    т.е хэш & 0011 1111 1111 1111 в данном случае, поэтому бакеты в данном HashSet будут отсортированы по возрастанию
    от 1 до 10000, и в каждом бакете будет соответственное значение без коллизий*/
  }
}
