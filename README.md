# Демо приложение коннектора для Сервера ККМ (Java)

Настольное приложение (Swing), которое показывает возможности библиотеки
[`skkm-connector`](https://github.com/kaw3var/SKKMConnectorJava) вживую:
для каждого метода коннектора есть готовый пример - его **исходный код** видно на
экране, а **ответ сервера** приходит после нажатия «Выполнить».

По сути это интерактивный справочник: слева - дерево примеров по группам API,
справа - что именно отправляем в коннектор и что получаем от Сервера ККМ.

![Демо приложение SKKMConnector](images/demo-app.png)

---

## Содержание

- [Возможности](#возможности)
- [Требования](#требования)
- [Запуск](#запуск)
- [Настройка подключения](#настройка-подключения)
- [Как устроены примеры](#как-устроены-примеры)
- [Добавить свой пример](#добавить-свой-пример)
- [Стек](#стек)
- [Лицензия](#лицензия)

---

## Возможности

- **Все группы REST API** — примеры разложены по дереву, повторяющему структуру
  Сервера ККМ: авторизация, администрирование (ККТ, служба), кассовые смены, отчёты,
  печать чеков, коррекции (ФФД 1.2 и 1.0.5), возвраты, наличные, нефискальные чеки
  (слипы, картинки, рекламные), маркировка, фискализация, очередь, шаблоны, операции.
- **Код запроса** — в панели «Запрос» показан реальный Java-код примера: как
  заполняются поля `SkkmConnector` и какой метод вызывается (с подсветкой синтаксиса).
- **Ответ сервера** — в панели «Ответ» выводится результат вызова (JSON/поля).
- **Живой сервер** — примеры реально обращаются к Серверу ККМ по указанному адресу.

---

## Требования

- **JDK 21** и **Maven 3.9+**.
- **Запущенный Сервер ККМ** — адрес и порт службы печати (по умолчанию
  `localhost:4398`); для примеров подойдёт эмулятор ККТ.
- **Библиотека `skkm-connector`** — демо берёт её из локального репозитория Maven
  (см. [Запуск](#запуск)).

---

## Запуск

Приложение ссылается на артефакт `ru.rbsoft:skkm-connector` **1.0.0** и ищет его в
локальном репозитории Maven (`~/.m2/repository`):

```xml
<dependency>
    <groupId>ru.rbsoft</groupId>
    <artifactId>skkm-connector</artifactId>
    <version>1.0.0</version>
</dependency>
```

1. Установите коннектор в локальный репозиторий (если его там ещё нет):

```powershell
cd C:\Users\user\Documents\Connector\SKKMConnectorJava
mvn clean install
```

   Подробности — в [README коннектора](READMEShortJava.md).
2. Соберите и запустите демо:

```powershell
cd Demo-SKKMConnectorJava
mvn clean package
java -jar target/skkm-demo-1.0.0-jar-with-dependencies.jar
```

Либо откройте папку демо в IntelliJ IDEA и запустите класс `rbsoftskkm.Program`.

3. Запустите Сервер ККМ, чтобы можно было к чему обращаться.

---

## Настройка подключения

В левой панели задаётся подключение — те же поля, что у `SkkmConnector`.
Значения по умолчанию (подсказки в полях):

![Панель подключения](images/connection-panel.png)

| Поле          | Пример           | Поле коннектора                         |
| ------------- | ---------------- | --------------------------------------- |
| Хост          | `localhost`      | `Host`                                  |
| Порт          | `4398`           | `Port`                                  |
| Токен         | `api_key`        | `Token`                                 |
| Устройство    | `Emu`            | `DeviceName`                            |
| Кассир        | `Иванов А.И.`    | `Cashier.Name`                          |
| ИНН кассира   | `500100732259`   | `Cashier.Vatin`                         |
| Id документа  | -                | `DocumentId`                            |
| Период с / по | последние 7 дней | `ShiftsFrom` / `ShiftsTo` (для списков) |

Токен нужен, только если на сервере выключен анонимный доступ. `Ping` работает
и без него.

---

## Как устроены примеры

Все примеры лежат в пакете `rbsoftskkm.examples` и попадают в сборку вместе с
исходниками, чтобы приложение могло показать их код в панели «Запрос». Путь в дереве
задаётся константой `GroupPath`, а не расположением файла: имя каталога в Java обязано
совпадать с именем пакета, поэтому папок с русскими названиями здесь нет.

При старте `ExampleHost` сканирует пакет `rbsoftskkm.examples`: находит все
классы-наследники `Sample` и сам собирает дерево — новый класс подхватывается без
регистрации где-либо ещё.

Каждый пример - класс-наследник `Sample` с константами пути/названия и одним
публичным методом, возвращающим `SkkmConnector` (префикс имени задаёт HTTP-метку
в дереве: `Get…` — GET, `Put…` — PUT, `Delete…` — DELETE, иначе POST):

```java
package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.*;
import rbsoftskkm.dto.enums.*;
import rbsoftskkm.dto.positions.*;

import java.math.BigDecimal;

public class CheckSample01 extends Sample {

    public static final String GroupPath = "Работа с ККМ|Печать чеков|Примеры чеков";
    public static final String Title = "Продажа (базовый чек)";

    public SkkmConnector PostCheckSample01() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.NewRequest();
        kkm.PaymentType = CheckType.Sale;
        kkm.TaxVariant = TaxSystem.ЕНВД;

        FiscalLine fiscalLine = new FiscalLine();
        fiscalLine.Name = "Бутылка с водой 1л.";
        fiscalLine.Quantity = BigDecimal.ONE;
        fiscalLine.Price = new BigDecimal("30");
        fiscalLine.Sum = new BigDecimal("30");
        fiscalLine.Tax = "20";
        fiscalLine.SignMethodCalculation = SignMethodCalculation.FullPayment;
        fiscalLine.SignCalculationObject = SignCalculationObject.Goods;
        fiscalLine.MeasureOfQuantity = MeasureOfQuantity.Piece;
        kkm.Positions.add(fiscalLine);

        Payments payments = new Payments();
        payments.Cash = new BigDecimal("30");
        kkm.Payments = payments;

        kkm.PrintCheck();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
```

- **`GroupPath`** — путь в дереве слева (разделитель `|`).
- **`Title`** — название примера в дереве.
- **Метод** — заполняет поля `SkkmConnector` (`kkm`) и вызывает метод коннектора;
  хост, порт, токен, касса и кассир подставляются из панели настроек через поля
  базового `Sample` (`deviceName`, `cashierName`, `cashierVatin`, `documentId`,
  `fromDate` / `toDate`).

Текст файла примера отображается в панели «Запрос»; результат вызова — в панели
«Ответ».

---

## Добавить свой пример

**В существующую группу** — создайте `.java`-файл в пакете `rbsoftskkm.examples`
(например, `MyXReport.java`) и добавьте класс с нужным `GroupPath`:

```java
package rbsoftskkm.examples;

import rbsoftskkm.core.SkkmConnector;
import rbsoftskkm.dto.Cashier;

public class MyXReport extends Sample {

    // Путь в дереве слева (разделитель |)
    public static final String GroupPath = "Работа с ККМ|Кассовые смены";
    // Название листа в дереве
    public static final String Title = "Мой X-отчёт";
    // Необязательно: порядок среди соседей (меньше — выше)
    public static final int SortOrder = 10;

    // Префикс метода: Get… / Put… / Delete… / иначе POST
    public SkkmConnector PostMyXReport() {
        kkm.DeviceName = deviceName;

        Cashier cashier = new Cashier();
        cashier.Name = cashierName;
        cashier.Vatin = cashierVatin;
        kkm.Cashier = cashier;

        kkm.ReportX();
        if (!kkm.Ok) {
            throw new IllegalStateException(kkm.ErrorDescription);
        }

        return kkm;
    }
}
```

**Новая группа** — задаётся той же константой `GroupPath`, новый узел появится в дереве
сам. Порядок корневых узлов и известных групп можно подправить в `ui/ExampleHost.java`
(`RootOrder`, `KnownOrder`).

Если примеру нужен Id документа из панели подключения, добавьте константу
`public static final boolean NeedDocumentId = true;` — приложение проверит поле
перед запуском.

После сохранения файла:

1. Пересоберите проект (`mvn package` или Build в IDE).
2. Пример появится в дереве сам — отдельная регистрация не нужна.
3. В панели «Запрос» будет виден исходный код этого файла, в «Ответ» — результат вызова.

Полное описание методов, полей и типов — в [API.md](API.md) и
[README коннектора](READMEShortJava.md).

---

## Стек

- **Swing** (входит в JDK) — интерфейс.
- **FlatLaf 3.5.4** — тема оформления.
- **skkm-connector 1.0.0** — сам коннектор, подключён из локального репозитория Maven.
- **JDK 21**.

## Лицензия

Распространяется свободно по лицензии **MIT**.

**Разработчик:** Жамбалов Батор / RBSoft · [rbsoft.ru](https://rbsoft.ru) ·
[online@rbsoft.ru](mailto:online@rbsoft.ru)
