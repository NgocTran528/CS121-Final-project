CS121 Final project proposal 

## Purpose
This project is to show what I learned in CS121 including object oriented programming with inheritance, polymorphism, and encapsulation, an interface, an abstract class, a data structure I wrote myself (a linked list), saving data with object serialization, and reading data from an API with JSON and GSON.

## Overview
Clinic manager is a text based program that runs a small doctor's office. It keeps track of patient, doctors, and appointments. A staff member logs in to add patients and doctors, book appointments, and view the schedule. A nurse logs in to check patients in when they arrive and add a note from the visit. A patience logs in to see their own appointments, book a new one, or cancel one. The doctors' open hours come from an API (a schedules.json file on GitHub). When a patient books, the program shows only the slots that nobody has taken yet. All the data is saved to a file when the program exits and loaded back when it starts, so nothing is lost between runs.

## Intended users
**Staff**: the receptionist who manages the patient and doctor lists and the schedule.
**Nurse**: checks patients in (by name or id) and records a note for each visit.
**Patient**: a person who comes to the clinic. Can only see, book, and cancel their own appointments.
**Doctor**: does not log in. Their open hours are in schedules.json (the API).

## Login credentials
| Role | Name | PIN |
|------|------|-----|
| Staff | `staff` | `1111` |
| Nurse | `nurse` | `2222` |
| Patient | `Alice` | `1234` |
| Patient | `Bob` | `5678` |

## Problems it solves
- Keeps patient and doctor information in one place
- Lets staff see every appointment in order
- Lets the nurse mark who has arrived and what happened at the visit
- Lets patients book and cancel without calling the office
- Does not lose data when the program closes
- No double booking: a slot disappears as soon as somebody takes it

## Technology
Java, command line only. Uses an interface (HasMenu), an abstract class (Person), an ArrayList for patients and doctors, a linked list written by hand for appointments, and object serialization for saving, and Gson 2.8.9 to read the doctor schedules from an API. The API is my own schedules.json file on GitHub, read through its raw link. Build with a makefile.

## Use case
```
Clinic Menu

0) Exit
1) Login as staff
2) Login as nurse
3) Login as patient

Action: 1
User name: staff
PIN: 1111
Login successful

Staff Menu
0) Exit this menu
1) List patients
2) List doctors
3) Add patient
4) Add doctor
5) Book appointment
6) View schedule

Action:5
Patient ID: 1
Doctor ID: 1
Date (mm/dd/yyyy): 12/01/2026
Reason: checkup
Appointment booked

Action: 6
Schedule
12/01/2026: Alice Smith with Dr.Jones - checkup

Action: 0

Clinic Menu

0) Exit
1) Login as staff
2) Login as nurse
3) Login as patient

Action: 2
User name: nurse
PIN: 2222
Login successful

Nurse Menu

0) Exit this menu
1) View schedule
2) Check in a patient
3) Add a note

Action: 2
Patient ID: 1
Date: 12/01/2026
Checked in

Action: 0

Clinic Menu

Action: 3
User name: Alice
PIN: 1234
Login successful

Patient Menu

0) Exit this menu
1) My appointments
2) Book appointment
3) Cancel appointment 

Action: 1
12/01/2026: Dr. Smith - checkup (checked in)
```

## Data design
**Person**: name, ID, PIN. Shared by everyone who logs in
**Patient / Nurse / Staff**: a Person with its own menu and getReport
**Doctor**: a Person, not used for login
**Appointment**: patientID, patientName, doctorID, doctorName, slot, reason, checkedIn, note
**AppointmentNode / AppointmentList**: a linked list of appointments with add, find, isTaken, remove, printAll, printForPatient.
**DoctorSchedule**: doctorId, name, slots[] same shape as one doctor in the JSON
**ScheduleList**: doctors[] same shape as the top of the JSON
**Clinic**: owns an ArrayList of patients, the AppointmentList, the ScheduleList, one Staff, and one Nurse. Loads schedules from the API, saves and loads with serialization.

## UML
```mermaid
classDiagram
direction TB
    class HasMenu {
        <<interface>>
        +menu() int
        +start() void
    }
    
    class Person {
        <<abstract>>
        #String name
        #int id
        #String PIN
        +login() boolean
        +login(name, pin) boolean
        +getName() String
        +getId() int
        +setPIN(pin) void
        +getReport()* String
    }
    
    class Patient {
        +menu() int
        +start() void
        +getReport() String
    }
    
    class Doctor {
        +menu() String
        +start() void
        +getReport() String
    }

    class Nurse {
        +menu() String
        +start() void
        +getReport() String
    }
    
    class Staff {
        +menu() int
        +start() void
        +getReport String
    }

    class Appointment {
        -int patientId
        -String patientName
        -int doctocId
        -String doctorName
        -String slot
        -String reason
        -boolean checkedIn
        -String note
        +getPatientId() int
        +getDoctorId() int
        +getDate() String
        +checkin() void
        +setNote(note) void
        +toString() String
    }

    class AppointmentNode {
        -Appointment data
        -AppointmentNode next
        +getData() Appointment
        +getNext() AppointmentNode
        +setNext(node) void
    }

    class AppointmentList {
        -AppointmentNode head
        +add(appt) add
        +isTaken(doctorId, slot) boolean
        +find(patientId, slot) Appointment
        +remove(patientId, slot) boolean
        +printAll() void
        +printForPatient(patientId) int
    }

    class DoctorSchedule {
        +int doctorId
        +String name
        +String[] slots
        +toString() String
    }
    
    class ScheduleList {
        +DoctorSchedule[] doctors
        +findDoctor(id) DoctorSchedule
        +printAll() void
    }

    class Clinic {
        -Staff staff
        -Nurse nurse
        -ArrayList~Patient~ patients
        -Appointment List appointments
        -ScheduleList schedules
        +main(args)$ void
        +menu() int
        +start() void
        +startStaff() void
        +listPatients() void
        +addPatient() void
        +startNurse() void
        +findPatientId(name) int
        +pickAppointment() Appointment
        +checkin() void
        +addNote() void
        +loginAsPatient() void
        +startPatient(p) void
        +bookAppointment() void
        +cancelAppointment(p) void
        +readStringFromURL(query) String
        +parseSchedules(json) ScheduleList
        +loadSchedules() void
        +sampleSchedules() ScheduleList
        +saveData() void
        +loadData() void
    }

    HasMenu <|.. Person
    HasMenu <|.. Clinic
    Person <|-- Patient
    Person <|-- Doctor
    Person <|-- Nurse
    Person <|-- Staff
    Clinic o-- Staff
    Clinic o-- Nurse
    Clinic o-- Patient: ArrayList
    Clinic *-- AppointmentList
    Clinic *-- ScheduleList
    Clinic o-- AppointmentList
    AppointmentList o-- AppointmentNode
    AppointmentNode o-- Appointment
    AppointmentNode --> AppointmentNode: next
    ScheduleList o-- DoctorSchedule
```

## OOP checklist
- Inheritance: Patient, Doctor, Staff, extend Person
- Polymorphism: getReport() and menu() are different in each subclass
- Encapsulation: all fields protected, getters and setters
- Abstraction: HasMenu interface, Person abstract class
- Aggregation: Clinic holds lists of the other classes
- Data structures: ArrayList and a linked list written by hand
- Composition: Clinic owns its AppointmnetList
- API: schedules read from a URL and parsed with Gson

## Milestones
1. Proposal and UML approved
2. HasMenu, Person, Patient - test Patient login
3. Doctor, Nurse, Staff
4. Appointment, AppointmentNode, AppointmentList - test add, find, print
5. Clinic with staff menu: add patient, add doctor, book, view
6. Nurse login and nurse menu: check in, add note
7. Patient login and patient menu
8. Save and load with serialization
9. API: schedules.json + Gson, book only open slots
10. Nurse can look up a patient by name

## Algorithm

### HasMenu
```
interface with two methods, no bodies
    String menu()
    void start()
```

### Person (abstract)

#### Person::login()
```
    ask for user name and PIN
    ok = login(name, pin)
    if ok print "Login successful" else print "Login failed"
    return ok
```

#### Person::login(name, pin)
```
    return true if name equals this name and pin equals this PIN
```

#### Person::setPIN
```
    if pin is 4 digits set PIN to it
    else print a message and set PIN to "0000"
```

#### Person::getReport
```
    abstract, each subclass writes its own
```

### Patient

#### Patient (constructor)
```
    name = name, id = id, PIN = pin, birthDate = birthDate
```

#### Patient::menu
```
    print "Patient Menu" and choices 0 to 3
    print "Action: "
    read a line and return it
```

#### Patient::start(appointments)
```
    keepGoing = true
    while keepGoing
        choice = menu()
        if "1" appointments.printForPatient(id)
        if "2" ask for doctor ID, date, reason
            make a new Appointment and appointment.add(it)
        if "3" ask for date
            appointment.remove(id, date)
        if "0" keepGoing = false
```

#### Patient::getReport
```
    return id, name, birthDate on 1 line
```

### Doctor

#### Doctor (constructor)
```
    name = name, id = id, PIN = pin, specialty = specialty
```

#### Doctor::menu / Doctor::start
```
    not used, left empty (doctors do not log in)
```

#### Doctor::getReport
```
    return id, "Dr." name, specialty on 1 line
```

### Nurse

#### Nurse (constructor)
```
    name = "nurse", id = 0, PIN = "0000"
```

#### Nurse::menu
```
    print "Nurse menu" and choices 0 to 3
    print "Action: "
    read a line and return it
```

#### Nurse::start
```
    empty, the Clinic runs the nurse menu in startNurse
```

#### Nurse::getReport
```
    return "Nurse: " and name
```

### Staff

#### Staff (constructor)
```
    name = "staff", id = 0, PIN = "0000"
```

#### Staff::menu
```
    print "Staff menu" and choices 0 to 6
    print "Action: "
    read a line and return it
```

#### Staff::start
```
    empty, the Clinic runs the staff menu in startStaff
```

#### Staff::getReport
```
    return "Staff: " and name
```

### Appointment

#### Appointment (constructor)
```
    patientId, doctorId, date, reason from the parameters
    checkIn = false
    note = ""
```

#### Appointment::toString
```
    build a string: date, patient ID, doctor ID, reason
    if checkedIn add "(checked in)"
    if note is not empty add " - " and the note
    reuturn it
```

### AppointmentNode

#### AppointmentNode (constructor)
```
    data = the appointment
    next = null
```

### AppointmentList

#### AppointmentList (constructor)
```
    head = null
```

#### ApppointmentList::add
```
    make a new node with the appointment
    if head is null
        head = new node
    else
        current = head
        while current.next is not null
            current = current.next
        current.next = new node
```

#### AppointmentList::find
```
    current = head
    while current is not null
        if current.data matches patientId and date
            return current.data
        current = current.next
    return null
```

#### AppointmentList::remove
```
    if head is null return
    if head.data matches patientId and date
        head = head.next
        return
    previous = head
    current = head.next
    while current is not null
        if current.data matches
            previous.next = current.next
            return
        previous = current
        current = current.next
```

#### AppointmentList::printAll
```
    current = head 
    while current is not null
        print current.data.toString()
        current = current.next
```

#### AppointmentList::printForPatient
```
    current = head 
    while current is not null
        if current.data.patientId equals patientId
            print current.data.toString()
        current = current.next
```

### Clinic

#### main
```
    make a new Clinic
```

#### Clinic (constructor)
```
    loadSampleData
    saveData
    loadData
    start
    save Data
```

#### Clinic::menu
```
    print "Clinic menu" and choices 0 to 3
    print "Action: "
    read a line and return it
```

#### Clinic::start
```
    keepGoing = true
    while keepGoing
        choice = menu()
        if "1" if staff.login() call startStaff
        if "2" if nurse.login() call startNurse
        if "3" call loginAsPatient
        if "0" keepGoing = false
```

#### Clinic::startStaff
```
    keepGoing = true
    while keepGoing
        choice = staff.menu()
        if "1" for each patient print getReport()
        if "2" for each doctor print getReport()
        if "3" call addPatient
        if "4" call addDoctor
        if "5" call bookAppointment
        if "6" appointments.printAll()
        if "0" keepGoing = false
```

#### Clinc::startNurse
```
    keepGoing = true
    while keepGoing
        choice = nurse.menu()
        if "1" appointments.printAll()
        if "2" call checkIn
        if "3" call addNote
        if "0" keepGoing = false
```

#### Clinic::loginAsPatient
```
    ask for name and pin
    found = false
    for each patient in patients
        if patient.login(name, pin)
            patient.start(appointments)
            found = true
        if not found print "No patient with that name and PIN"
```

#### Clinic::addPatient
```
    ask for name, PIN, birth date
    id = patient.size() + 1
    make a new Patient and add it to patients
```

#### Clinic::addDoctor
```
    ask for name, PIN, specialty
    id = doctors.size() + 1
    make a new Doctor and add it to doctors
```

#### Clinic::bookAppointment
```
    ask for patient ID, doctor ID, date, reason
    make a new Appointment
    appointment.add(it)
    print "Appointment booked"
```

#### Clinic::checkIn
```
    ask for patient ID and date
    a = appointments.find(patientId, date)
    if a is not null
        a.setCheckedIn(true)
        print "Checked in"
    else print "not found"
```

#### Clinic::addNote
```
    ask for patient ID and date
    a = appointments.find(patientId, date)
    if a is not null
        ask for the note
        a.setNote(note)
    else print "not found"
```

#### Clinic::loadSampleData
```
    make new empty patients, doctors, appointments
    add patient Alice(id 1, pin 1111)
    add patient Bob (id 2, pin 2222)
    add doctor Jones (id 1, cardiology)
    add doctor Lee (id 2, pediatrics)
    add one sample appointment for Alice with Dr. Jones
```

#### Clinc::saveData
```
    try
        open clinic.dat for output
        write patients, then doctors, then appointments
        close the file
    catch print the error
```

#### Clinic::loadData
```
    try
        open clinic.dat for input
        read patients, doctors, appointments and cast each one
        close the file
    catch
        print "Could not load, using sample data"
        call loadSampleData
```
