╔═ Index auth user does not exist ═╗
<!DOCTYPE html>
<html class="h-dvh" data-theme="light">
  <head>
    <META http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="UTF-8">
    <meta content="width-device-width, initial-scale=1.0" name="viewport">
    <title>MediLabo Solution</title>
    <link href="/css/daisyui.min.css" rel="stylesheet" type="text/css">
    <script src="/js/tailwind.min.js"></script>
  </head>
  <body class="flex flex-1 flex-col h-screen w-screen items-center place-items-center justify-center" id="root">
    <div class="navbar bg-base-100 shadow-sm w-screen">
      <div class="navbar-start">
        <a class="btn btn-ghost -text-xl link link-hover" href="/">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
        </a>
      </div>
      <div class="navbar-end">
        <ul class="menu menu-horizontal space-x-8">
          <div class="dropdown">
            <button class="btn">User</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/user/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <div class="dropdown">
            <button class="btn">Consultation</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/consultation/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <li>
            <a class="btn" href="/auth/log-out/" role="button">Log out</a>
          </li>
        </ul>
      </div>
    </div>
    <div class="flex flex-1 flex-col justify-center">
      <script>
                    let alertError = {"type":"com.medilabosolutions.errors.EErrorCrud.DoesNotExist","error":"EErrorCrud$DoesNotExist","status":"BAD_REQUEST","value":{"id":"01234567-abcd-1abc-abcd-0123456789ab"},"message":"Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist."}
                     console.log(`Server error: \n${JSON.stringify(alertError, null, 4)}`)
                     </script>
      <div class="alert alert-warning flex flex-col alert alert-warning" role="alert">
        <div class="avatar">
          <div class="rounded w-8">
            <img src="/icons/outline/exclamation-triangle.svg">
          </div>
        </div>
        <p>Oops! Something went wrong.</p>
        <div class="avatar">
          <div class="rounded w-8">
            <img src="/icons/outline/face-frown.svg">
          </div>
        </div>
      </div>
    </div>
  </body>
</html>

╔═ Index auth user exist ═╗
<!DOCTYPE html>
<html class="h-dvh" data-theme="light">
  <head>
    <META http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="UTF-8">
    <meta content="width-device-width, initial-scale=1.0" name="viewport">
    <title>MediLabo Solution</title>
    <link href="/css/daisyui.min.css" rel="stylesheet" type="text/css">
    <script src="/js/tailwind.min.js"></script>
  </head>
  <body class="flex flex-1 flex-col h-screen w-screen items-center place-items-center justify-center" id="root">
    <div class="navbar bg-base-100 shadow-sm w-screen">
      <div class="navbar-start">
        <a class="btn btn-ghost -text-xl link link-hover" href="/">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
        </a>
      </div>
      <div class="navbar-end">
        <ul class="menu menu-horizontal space-x-8">
          <div class="dropdown">
            <button class="btn">User</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/user/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <div class="dropdown">
            <button class="btn">Consultation</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/consultation/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <li>
            <a class="btn" href="/auth/log-out/" role="button">Log out</a>
          </li>
        </ul>
      </div>
    </div>
    <div class="flex flex-1 flex-col m-8 space-y-8 justify-center">
      <ul class="bg-base-100 list rounded-box shadow-md">
        <li class="p-4 pb-2 text-xs opacity-60 tracking-wide">My user</li>
        <li class="list-row">
          <p>id</p>
          <p>01234567-abcd-1abc-abcd-0123456789ab</p>
        </li>
        <li class="list-row">
          <p>surname</p>
          <p>John</p>
        </li>
        <li class="list-row">
          <p>name</p>
          <p>Doe</p>
        </li>
        <li class="list-row">
          <p>role</p>
          <p>Patient</p>
        </li>
        <li class="list-row">
          <p>password</p>
          <p>$argon2id$v=19$m=12288,t=3,p=1$MHhERUFEQkVFRg$N2UbhKctKWFu79TS//OtFogf40GDPeL+iYWw57Z+s/Q</p>
        </li>
        <li class="list-row">
          <p>birthday</p>
          <p>1970-01-01</p>
        </li>
        <li class="list-row">
          <p>gender</p>
          <p>Man</p>
        </li>
        <li class="list-row">
          <p>address</p>
          <p>John Doe Address</p>
        </li>
        <li class="list-row">
          <p>phoneNumber</p>
          <p>111-222-1337</p>
        </li>
        <li class="list-row">
          <p>timestamp</p>
          <p>1970-01-01T00:00:00Z</p>
        </li>
        <li class="list-row">
          <p>lastUpdatedTimestamp</p>
          <p>1970-01-01T00:00:00Z</p>
        </li>
      </ul>
      <div class="border border-base-content/5 bg-base-100 overflow-x-auto rounded-box">
        <table class="table table-zebra">
          <thead>
            <tr>
              <th>My consultations</th>
            </tr>
            <tr>
              <th>id</th><th>user</th><th>symptoms</th><th>notes</th><th>timestamp</th><th>lastUpdatedTimestamp</th><th>risk</th>
            </tr>
          </thead>
          <tbody>
            <tr>
              <td>"01234567-abcd-1abc-abcd-0123456789ab"</td><td>{"id":"01234567-abcd-1abc-abcd-0123456789ab","gender":"Man","birthday":"1970-01-01","age":55,"isYoung":false}</td><td>["Smoker"]</td><td>["John Doe notes"]</td><td>"1970-01-01T00:00:00Z"</td><td>"1970-01-01T00:00:00Z"</td><td>"None"</td>
            </tr>
            <tr>
              <td>"01234567-abcd-1abc-abcd-0123456789ab"</td><td>{"id":"01234567-abcd-1abc-abcd-0123456789ab","gender":"Man","birthday":"1970-01-01","age":55,"isYoung":false}</td><td>["Smoker"]</td><td>["John Doe notes"]</td><td>"1970-01-01T00:00:00Z"</td><td>"1970-01-01T00:00:00Z"</td><td>"None"</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </body>
</html>

╔═ User create auth user does not exist ═╗
<!DOCTYPE html>
<html class="h-dvh" data-theme="light">
  <head>
    <META http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="UTF-8">
    <meta content="width-device-width, initial-scale=1.0" name="viewport">
    <title>MediLabo Solution</title>
    <link href="/css/daisyui.min.css" rel="stylesheet" type="text/css">
    <script src="/js/tailwind.min.js"></script>
  </head>
  <body class="flex flex-1 flex-col h-screen w-screen items-center place-items-center justify-center" id="root">
    <div class="navbar bg-base-100 shadow-sm w-screen">
      <div class="navbar-start">
        <a class="btn btn-ghost -text-xl link link-hover" href="/">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
        </a>
      </div>
      <div class="navbar-end">
        <ul class="menu menu-horizontal space-x-8">
          <div class="dropdown">
            <button class="btn">User</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/user/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <div class="dropdown">
            <button class="btn">Consultation</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/consultation/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <li>
            <a class="btn" href="/auth/log-out/" role="button">Log out</a>
          </li>
        </ul>
      </div>
    </div>
    <div class="flex flex-1 flex-col justify-center">
      <script>
                    let alertError = {"type":"com.medilabosolutions.errors.EErrorCrud.DoesNotExist","error":"EErrorCrud$DoesNotExist","status":"BAD_REQUEST","value":{"id":"01234567-abcd-1abc-abcd-0123456789ab"},"message":"Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist."}
                     console.log(`Server error: \n${JSON.stringify(alertError, null, 4)}`)
                     </script>
      <div class="alert alert-warning flex flex-col alert alert-warning" role="alert">
        <div class="avatar">
          <div class="rounded w-8">
            <img src="/icons/outline/exclamation-triangle.svg">
          </div>
        </div>
        <p>Oops! Something went wrong.</p>
        <div class="avatar">
          <div class="rounded w-8">
            <img src="/icons/outline/face-frown.svg">
          </div>
        </div>
      </div>
    </div>
  </body>
</html>

╔═ User create auth user exist ═╗
<!DOCTYPE html>
<html class="h-dvh" data-theme="light">
  <head>
    <META http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="UTF-8">
    <meta content="width-device-width, initial-scale=1.0" name="viewport">
    <title>MediLabo Solution</title>
    <link href="/css/daisyui.min.css" rel="stylesheet" type="text/css">
    <script src="/js/tailwind.min.js"></script>
  </head>
  <body class="flex flex-1 flex-col h-screen w-screen items-center place-items-center justify-center" id="root">
    <div class="navbar bg-base-100 shadow-sm w-screen">
      <div class="navbar-start">
        <a class="btn btn-ghost -text-xl link link-hover" href="/">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
        </a>
      </div>
      <div class="navbar-end">
        <ul class="menu menu-horizontal space-x-8">
          <div class="dropdown">
            <button class="btn">User</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/user/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <div class="dropdown">
            <button class="btn">Consultation</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/consultation/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <li>
            <a class="btn" href="/auth/log-out/" role="button">Log out</a>
          </li>
        </ul>
      </div>
    </div>
    <form action="./" class="flex flex-1 flex-col m-8 space-y-8 justify-center" method="post">
      <fieldset class="fieldset bg-base-200 border-base-300 rounded-box w-xs border space-y-1 p-4">
        <legend class="fieldset-legend">User</legend><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/user.svg">
            </div>
          </div>
          Surname
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="surname" placeholder="John" type="text"><label class="label">Name
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="name" placeholder="Doe" type="text"><label class="Label">Role
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" disabled name="role" placeholder="Patient"><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/key.svg">
            </div>
          </div>
          Password
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="password" placeholder="Password" type="password"><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/cake.svg">
            </div>
          </div>
          Birthday
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="birthday" placeholder="1970-01-01" type="date"><label class="label">Gender
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label>
        <div class="flex justify-around">
          <div class="space-x-2">
            <label for="radioMan">Man</label><input checked class="radio" id="radioMan" name="gender" type="radio" value="Man">
          </div>
          <div class="space-x-2">
            <label for="radioWoman">Woman</label><input class="radio" id="radioWoman" name="gender" type="radio" value="Woman">
          </div>
        </div>
        <label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/home.svg">
            </div>
          </div>
          Address
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="address" placeholder="John Doe Address" type="text"><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/phone.svg">
            </div>
          </div>
          PhoneNumber
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="phoneNumber" pattern="^(\d{3}-){2}\d{4}$" placeholder="111-222-1337" type="tel"><button class="btn btn-info">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/plus.svg">
            </div>
          </div>
          Create user</button>
      </fieldset>
    </form>
  </body>
</html>

╔═ User create auth user exist with error ═╗
<!DOCTYPE html>
<html class="h-dvh" data-theme="light">
  <head>
    <META http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="UTF-8">
    <meta content="width-device-width, initial-scale=1.0" name="viewport">
    <title>MediLabo Solution</title>
    <link href="/css/daisyui.min.css" rel="stylesheet" type="text/css">
    <script src="/js/tailwind.min.js"></script>
  </head>
  <body class="flex flex-1 flex-col h-screen w-screen items-center place-items-center justify-center" id="root">
    <div class="navbar bg-base-100 shadow-sm w-screen">
      <div class="navbar-start">
        <a class="btn btn-ghost -text-xl link link-hover" href="/">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
        </a>
      </div>
      <div class="navbar-end">
        <ul class="menu menu-horizontal space-x-8">
          <div class="dropdown">
            <button class="btn">User</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/user/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <div class="dropdown">
            <button class="btn">Consultation</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/consultation/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <li>
            <a class="btn" href="/auth/log-out/" role="button">Log out</a>
          </li>
        </ul>
      </div>
    </div>
    <form action="./" class="flex flex-1 flex-col m-8 space-y-8 justify-center" method="post">
      <fieldset class="fieldset bg-base-200 border-base-300 rounded-box w-xs border space-y-1 p-4">
        <legend class="fieldset-legend">User</legend>
        <div class="flex flex-1 flex-col justify-center">
          <script>
                    let alertError = {"type":"com.medilabosolutions.errors.EErrorCrud.AlreadyExist","error":"EErrorCrud$AlreadyExist","status":"BAD_REQUEST","value":{"id":"01234567-abcd-1abc-abcd-0123456789ab"},"message":"Item '01234567-abcd-1abc-abcd-0123456789ab' already exist."}
                     console.log(`Server error: \n${JSON.stringify(alertError, null, 4)}`)
                     </script>
          <div class="alert alert-warning flex flex-col alert alert-warning" role="alert">
            <div class="avatar">
              <div class="rounded w-8">
                <img src="/icons/outline/exclamation-triangle.svg">
              </div>
            </div>
            <p>Oops! Something went wrong.</p>
            <div class="avatar">
              <div class="rounded w-8">
                <img src="/icons/outline/face-frown.svg">
              </div>
            </div>
          </div>
        </div>
        <label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/user.svg">
            </div>
          </div>
          Surname
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="surname" placeholder="John" type="text"><label class="label">Name
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="name" placeholder="Doe" type="text"><label class="Label">Role
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" disabled name="role" placeholder="Patient"><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/key.svg">
            </div>
          </div>
          Password
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="password" placeholder="Password" type="password"><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/cake.svg">
            </div>
          </div>
          Birthday
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="birthday" placeholder="1970-01-01" type="date"><label class="label">Gender
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label>
        <div class="flex justify-around">
          <div class="space-x-2">
            <label for="radioMan">Man</label><input checked class="radio" id="radioMan" name="gender" type="radio" value="Man">
          </div>
          <div class="space-x-2">
            <label for="radioWoman">Woman</label><input class="radio" id="radioWoman" name="gender" type="radio" value="Woman">
          </div>
        </div>
        <label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/home.svg">
            </div>
          </div>
          Address
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="address" placeholder="John Doe Address" type="text"><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/phone.svg">
            </div>
          </div>
          PhoneNumber
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="phoneNumber" pattern="^(\d{3}-){2}\d{4}$" placeholder="111-222-1337" type="tel"><button class="btn btn-info">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/plus.svg">
            </div>
          </div>
          Create user</button>
      </fieldset>
    </form>
  </body>
</html>

╔═ User delete auth user does not exist ═╗
<!DOCTYPE html>
<html class="h-dvh" data-theme="light">
  <head>
    <META http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="UTF-8">
    <meta content="width-device-width, initial-scale=1.0" name="viewport">
    <title>MediLabo Solution</title>
    <link href="/css/daisyui.min.css" rel="stylesheet" type="text/css">
    <script src="/js/tailwind.min.js"></script>
  </head>
  <body class="flex flex-1 flex-col h-screen w-screen items-center place-items-center justify-center" id="root">
    <div class="navbar bg-base-100 shadow-sm w-screen">
      <div class="navbar-start">
        <a class="btn btn-ghost -text-xl link link-hover" href="/">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
        </a>
      </div>
      <div class="navbar-end">
        <ul class="menu menu-horizontal space-x-8">
          <div class="dropdown">
            <button class="btn">User</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/user/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <div class="dropdown">
            <button class="btn">Consultation</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/consultation/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <li>
            <a class="btn" href="/auth/log-out/" role="button">Log out</a>
          </li>
        </ul>
      </div>
    </div>
    <div class="flex flex-1 flex-col justify-center">
      <script>
                    let alertError = {"type":"com.medilabosolutions.errors.EErrorCrud.DoesNotExist","error":"EErrorCrud$DoesNotExist","status":"BAD_REQUEST","value":{"id":"01234567-abcd-1abc-abcd-0123456789ab"},"message":"Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist."}
                     console.log(`Server error: \n${JSON.stringify(alertError, null, 4)}`)
                     </script>
      <div class="alert alert-warning flex flex-col alert alert-warning" role="alert">
        <div class="avatar">
          <div class="rounded w-8">
            <img src="/icons/outline/exclamation-triangle.svg">
          </div>
        </div>
        <p>Oops! Something went wrong.</p>
        <div class="avatar">
          <div class="rounded w-8">
            <img src="/icons/outline/face-frown.svg">
          </div>
        </div>
      </div>
    </div>
  </body>
</html>

╔═ User delete auth user exist ═╗
<!DOCTYPE html>
<html class="h-dvh" data-theme="light">
  <head>
    <META http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="UTF-8">
    <meta content="width-device-width, initial-scale=1.0" name="viewport">
    <title>MediLabo Solution</title>
    <link href="/css/daisyui.min.css" rel="stylesheet" type="text/css">
    <script src="/js/tailwind.min.js"></script>
  </head>
  <body class="flex flex-1 flex-col h-screen w-screen items-center place-items-center justify-center" id="root">
    <div class="navbar bg-base-100 shadow-sm w-screen">
      <div class="navbar-start">
        <a class="btn btn-ghost -text-xl link link-hover" href="/">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
        </a>
      </div>
      <div class="navbar-end">
        <ul class="menu menu-horizontal space-x-8">
          <div class="dropdown">
            <button class="btn">User</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/user/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <div class="dropdown">
            <button class="btn">Consultation</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/consultation/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <li>
            <a class="btn" href="/auth/log-out/" role="button">Log out</a>
          </li>
        </ul>
      </div>
    </div>
    <form action="./" class="flex flex-1 flex-col m-8 space-y-8 justify-center" method="post">
      <fieldset class="fieldset bg-base-200 border-base-300 rounded-box w-xs border space-y-1 p-4">
        <legend class="fieldset-legend">User</legend><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/identification.svg">
            </div>
          </div>
          Id</label><select class="select" name="id" required="required"><option disabled selected>Id</option><option value="01234567-abcd-1abc-abcd-0123456789ab">John Doe (01234567-abcd-1abc-abcd-0123456789ab)</option><option value="76543210-dcba-cba1-dcba-ba9876543210">Jane Doe (76543210-dcba-cba1-dcba-ba9876543210)</option></select><button class="btn btn-error">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/trash.svg">
            </div>
          </div>
          Delete user</button>
      </fieldset>
    </form>
  </body>
</html>

╔═ User delete auth user exist with error ═╗
<!DOCTYPE html>
<html class="h-dvh" data-theme="light">
  <head>
    <META http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="UTF-8">
    <meta content="width-device-width, initial-scale=1.0" name="viewport">
    <title>MediLabo Solution</title>
    <link href="/css/daisyui.min.css" rel="stylesheet" type="text/css">
    <script src="/js/tailwind.min.js"></script>
  </head>
  <body class="flex flex-1 flex-col h-screen w-screen items-center place-items-center justify-center" id="root">
    <div class="navbar bg-base-100 shadow-sm w-screen">
      <div class="navbar-start">
        <a class="btn btn-ghost -text-xl link link-hover" href="/">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
        </a>
      </div>
      <div class="navbar-end">
        <ul class="menu menu-horizontal space-x-8">
          <div class="dropdown">
            <button class="btn">User</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/user/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <div class="dropdown">
            <button class="btn">Consultation</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/consultation/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <li>
            <a class="btn" href="/auth/log-out/" role="button">Log out</a>
          </li>
        </ul>
      </div>
    </div>
    <form action="./" class="flex flex-1 flex-col m-8 space-y-8 justify-center" method="post">
      <fieldset class="fieldset bg-base-200 border-base-300 rounded-box w-xs border space-y-1 p-4">
        <legend class="fieldset-legend">User</legend>
        <div class="flex flex-1 flex-col justify-center">
          <script>
                    let alertError = {"type":"com.medilabosolutions.errors.EErrorCrud.AlreadyExist","error":"EErrorCrud$AlreadyExist","status":"BAD_REQUEST","value":{"id":"01234567-abcd-1abc-abcd-0123456789ab"},"message":"Item '01234567-abcd-1abc-abcd-0123456789ab' already exist."}
                     console.log(`Server error: \n${JSON.stringify(alertError, null, 4)}`)
                     </script>
          <div class="alert alert-warning flex flex-col alert alert-warning" role="alert">
            <div class="avatar">
              <div class="rounded w-8">
                <img src="/icons/outline/exclamation-triangle.svg">
              </div>
            </div>
            <p>Oops! Something went wrong.</p>
            <div class="avatar">
              <div class="rounded w-8">
                <img src="/icons/outline/face-frown.svg">
              </div>
            </div>
          </div>
        </div>
        <label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/identification.svg">
            </div>
          </div>
          Id</label><select class="select" name="id" required="required"><option disabled selected>Id</option><option value="01234567-abcd-1abc-abcd-0123456789ab">John Doe (01234567-abcd-1abc-abcd-0123456789ab)</option><option value="76543210-dcba-cba1-dcba-ba9876543210">Jane Doe (76543210-dcba-cba1-dcba-ba9876543210)</option></select><button class="btn btn-error">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/trash.svg">
            </div>
          </div>
          Delete user</button>
      </fieldset>
    </form>
  </body>
</html>

╔═ User edit auth user does not exist ═╗
<!DOCTYPE html>
<html class="h-dvh" data-theme="light">
  <head>
    <META http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="UTF-8">
    <meta content="width-device-width, initial-scale=1.0" name="viewport">
    <title>MediLabo Solution</title>
    <link href="/css/daisyui.min.css" rel="stylesheet" type="text/css">
    <script src="/js/tailwind.min.js"></script>
  </head>
  <body class="flex flex-1 flex-col h-screen w-screen items-center place-items-center justify-center" id="root">
    <div class="navbar bg-base-100 shadow-sm w-screen">
      <div class="navbar-start">
        <a class="btn btn-ghost -text-xl link link-hover" href="/">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
        </a>
      </div>
      <div class="navbar-end">
        <ul class="menu menu-horizontal space-x-8">
          <div class="dropdown">
            <button class="btn">User</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/user/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <div class="dropdown">
            <button class="btn">Consultation</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/consultation/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <li>
            <a class="btn" href="/auth/log-out/" role="button">Log out</a>
          </li>
        </ul>
      </div>
    </div>
    <div class="flex flex-1 flex-col justify-center">
      <script>
                    let alertError = {"type":"com.medilabosolutions.errors.EErrorCrud.DoesNotExist","error":"EErrorCrud$DoesNotExist","status":"BAD_REQUEST","value":{"id":"01234567-abcd-1abc-abcd-0123456789ab"},"message":"Item '01234567-abcd-1abc-abcd-0123456789ab' does not exist."}
                     console.log(`Server error: \n${JSON.stringify(alertError, null, 4)}`)
                     </script>
      <div class="alert alert-warning flex flex-col alert alert-warning" role="alert">
        <div class="avatar">
          <div class="rounded w-8">
            <img src="/icons/outline/exclamation-triangle.svg">
          </div>
        </div>
        <p>Oops! Something went wrong.</p>
        <div class="avatar">
          <div class="rounded w-8">
            <img src="/icons/outline/face-frown.svg">
          </div>
        </div>
      </div>
    </div>
  </body>
</html>

╔═ User edit auth user exist ═╗
<!DOCTYPE html>
<html class="h-dvh" data-theme="light">
  <head>
    <META http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="UTF-8">
    <meta content="width-device-width, initial-scale=1.0" name="viewport">
    <title>MediLabo Solution</title>
    <link href="/css/daisyui.min.css" rel="stylesheet" type="text/css">
    <script src="/js/tailwind.min.js"></script>
  </head>
  <body class="flex flex-1 flex-col h-screen w-screen items-center place-items-center justify-center" id="root">
    <div class="navbar bg-base-100 shadow-sm w-screen">
      <div class="navbar-start">
        <a class="btn btn-ghost -text-xl link link-hover" href="/">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
        </a>
      </div>
      <div class="navbar-end">
        <ul class="menu menu-horizontal space-x-8">
          <div class="dropdown">
            <button class="btn">User</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/user/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <div class="dropdown">
            <button class="btn">Consultation</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/consultation/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <li>
            <a class="btn" href="/auth/log-out/" role="button">Log out</a>
          </li>
        </ul>
      </div>
    </div>
    <form action="./" class="flex flex-1 flex-col m-8 space-y-8 justify-center" method="post">
      <fieldset class="fieldset bg-base-200 border-base-300 rounded-box w-xs border space-y-1 p-4">
        <legend class="fieldset-legend">User</legend><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/user.svg">
            </div>
          </div>
          Surname
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="surname" placeholder="John" type="text"><label class="label">Name
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="name" placeholder="Doe" type="text"><label class="Label">Role
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" disabled name="role" placeholder="Patient"><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/key.svg">
            </div>
          </div>
          Password
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="password" placeholder="Password" type="password"><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/cake.svg">
            </div>
          </div>
          Birthday
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="birthday" placeholder="1970-01-01" type="date"><label class="label">Gender
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label>
        <div class="flex justify-around">
          <div class="space-x-2">
            <label for="radioMan">Man</label><input checked class="radio" id="radioMan" name="gender" type="radio" value="Man">
          </div>
          <div class="space-x-2">
            <label for="radioWoman">Woman</label><input class="radio" id="radioWoman" name="gender" type="radio" value="Woman">
          </div>
        </div>
        <label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/home.svg">
            </div>
          </div>
          Address
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="address" placeholder="John Doe Address" type="text"><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/phone.svg">
            </div>
          </div>
          PhoneNumber
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="phoneNumber" pattern="^(\d{3}-){2}\d{4}$" placeholder="111-222-1337" type="tel"><button class="btn btn-info">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/pencil.svg">
            </div>
          </div>
          Edit user</button>
      </fieldset>
    </form>
  </body>
</html>

╔═ User edit auth user exist with error ═╗
<!DOCTYPE html>
<html class="h-dvh" data-theme="light">
  <head>
    <META http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta charset="UTF-8">
    <meta content="width-device-width, initial-scale=1.0" name="viewport">
    <title>MediLabo Solution</title>
    <link href="/css/daisyui.min.css" rel="stylesheet" type="text/css">
    <script src="/js/tailwind.min.js"></script>
  </head>
  <body class="flex flex-1 flex-col h-screen w-screen items-center place-items-center justify-center" id="root">
    <div class="navbar bg-base-100 shadow-sm w-screen">
      <div class="navbar-start">
        <a class="btn btn-ghost -text-xl link link-hover" href="/">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
        </a>
      </div>
      <div class="navbar-end">
        <ul class="menu menu-horizontal space-x-8">
          <div class="dropdown">
            <button class="btn">User</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/user/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/user/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <div class="dropdown">
            <button class="btn">Consultation</button>
            <ul class="dropdown-content menu bg-base-100 rounded-box w-52 z-1 p-2 space-y-2 shadow-sm">
              <li>
                <li>
                  <a class="btn" href="/consultation/create/" role="button">Create</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/edit/" role="button">Edit</a>
                </li>
              </li>
              <li>
                <li>
                  <a class="btn" href="/consultation/delete/" role="button">Delete</a>
                </li>
              </li>
            </ul>
          </div>
          <li>
            <a class="btn" href="/auth/log-out/" role="button">Log out</a>
          </li>
        </ul>
      </div>
    </div>
    <form action="./" class="flex flex-1 flex-col m-8 space-y-8 justify-center" method="post">
      <fieldset class="fieldset bg-base-200 border-base-300 rounded-box w-xs border space-y-1 p-4">
        <legend class="fieldset-legend">User</legend>
        <div class="flex flex-1 flex-col justify-center">
          <script>
                    let alertError = {"type":"com.medilabosolutions.errors.EErrorCrud.AlreadyExist","error":"EErrorCrud$AlreadyExist","status":"BAD_REQUEST","value":{"id":"01234567-abcd-1abc-abcd-0123456789ab"},"message":"Item '01234567-abcd-1abc-abcd-0123456789ab' already exist."}
                     console.log(`Server error: \n${JSON.stringify(alertError, null, 4)}`)
                     </script>
          <div class="alert alert-warning flex flex-col alert alert-warning" role="alert">
            <div class="avatar">
              <div class="rounded w-8">
                <img src="/icons/outline/exclamation-triangle.svg">
              </div>
            </div>
            <p>Oops! Something went wrong.</p>
            <div class="avatar">
              <div class="rounded w-8">
                <img src="/icons/outline/face-frown.svg">
              </div>
            </div>
          </div>
        </div>
        <label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/user.svg">
            </div>
          </div>
          Surname
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="surname" placeholder="John" type="text"><label class="label">Name
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="name" placeholder="Doe" type="text"><label class="Label">Role
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" disabled name="role" placeholder="Patient"><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/key.svg">
            </div>
          </div>
          Password
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="password" placeholder="Password" type="password"><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/cake.svg">
            </div>
          </div>
          Birthday
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="birthday" placeholder="1970-01-01" type="date"><label class="label">Gender
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label>
        <div class="flex justify-around">
          <div class="space-x-2">
            <label for="radioMan">Man</label><input checked class="radio" id="radioMan" name="gender" type="radio" value="Man">
          </div>
          <div class="space-x-2">
            <label for="radioWoman">Woman</label><input class="radio" id="radioWoman" name="gender" type="radio" value="Woman">
          </div>
        </div>
        <label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/home.svg">
            </div>
          </div>
          Address
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="address" placeholder="John Doe Address" type="text"><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/phone.svg">
            </div>
          </div>
          PhoneNumber
          <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
        </label><input class="input" name="phoneNumber" pattern="^(\d{3}-){2}\d{4}$" placeholder="111-222-1337" type="tel"><button class="btn btn-info">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/pencil.svg">
            </div>
          </div>
          Edit user</button>
      </fieldset>
    </form>
  </body>
</html>

╔═ [end of file] ═╗
