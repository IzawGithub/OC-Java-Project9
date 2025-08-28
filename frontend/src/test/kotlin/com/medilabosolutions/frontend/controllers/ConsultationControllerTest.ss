╔═ Consultation create auth user does not exist ═╗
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

╔═ Consultation create auth user exist ═╗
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
        <legend class="fieldset-legend">Consultation</legend><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/identification.svg">
            </div>
          </div>
          User id</label><select class="select" name="userId" required="required"><option disabled selected>Id</option><option value="01234567-abcd-1abc-abcd-0123456789ab">John Doe (01234567-abcd-1abc-abcd-0123456789ab)</option><option value="76543210-dcba-cba1-dcba-ba9876543210">Jane Doe (76543210-dcba-cba1-dcba-ba9876543210)</option></select><label class="label">Symptoms</label><textarea class="input" name="symptoms" placeholder="Symptoms" required="required"></textarea>
        <p class="label">
          Symptoms are: 
          <br>
           - Anormal
          <br>
          - Antibody
          <br>
          - Cholesterol
          <br>
          - Glycohemoglobin
          <br>
          - Height
          <br>
          - Microalbuminuria
          <br>
          - Reaction
          <br>
          - Relapse
          <br>
          - Smoker
          <br>
          - Vertigo
          <br>
          - Weight
        </p>
        <label class="label">Notes</label><textarea class="input" name="notes" placeholder="Notes" required="required"></textarea><button class="btn btn-info">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/plus.svg">
            </div>
          </div>
          Create consultation</button>
      </fieldset>
    </form>
  </body>
</html>

╔═ Consultation create auth user exist with error ═╗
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
        <legend class="fieldset-legend">Consultation</legend>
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
          User id</label><select class="select" name="userId" required="required"><option disabled selected>Id</option><option value="01234567-abcd-1abc-abcd-0123456789ab">John Doe (01234567-abcd-1abc-abcd-0123456789ab)</option><option value="76543210-dcba-cba1-dcba-ba9876543210">Jane Doe (76543210-dcba-cba1-dcba-ba9876543210)</option></select><label class="label">Symptoms</label><textarea class="input" name="symptoms" placeholder="Symptoms" required="required"></textarea>
        <p class="label">
          Symptoms are: 
          <br>
           - Anormal
          <br>
          - Antibody
          <br>
          - Cholesterol
          <br>
          - Glycohemoglobin
          <br>
          - Height
          <br>
          - Microalbuminuria
          <br>
          - Reaction
          <br>
          - Relapse
          <br>
          - Smoker
          <br>
          - Vertigo
          <br>
          - Weight
        </p>
        <label class="label">Notes</label><textarea class="input" name="notes" placeholder="Notes" required="required"></textarea><button class="btn btn-info">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/plus.svg">
            </div>
          </div>
          Create consultation</button>
      </fieldset>
    </form>
  </body>
</html>

╔═ Consultation delete auth user does not exist ═╗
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

╔═ Consultation delete auth user exist ═╗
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
        <legend class="fieldset-legend">Consultation</legend><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/identification.svg">
            </div>
          </div>
          Id</label><select class="select" name="id" required="required"><option disabled selected>Id</option><option value="01234567-abcd-1abc-abcd-0123456789ab">01234567-abcd-1abc-abcd-0123456789ab</option><option value="01234567-abcd-1abc-abcd-0123456789ab">01234567-abcd-1abc-abcd-0123456789ab</option></select><button class="btn btn-error">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/trash.svg">
            </div>
          </div>
          Delete consultation</button>
      </fieldset>
    </form>
  </body>
</html>

╔═ Consultation delete auth user exist with error ═╗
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
        <legend class="fieldset-legend">Consultation</legend>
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
          Id</label><select class="select" name="id" required="required"><option disabled selected>Id</option><option value="01234567-abcd-1abc-abcd-0123456789ab">01234567-abcd-1abc-abcd-0123456789ab</option><option value="01234567-abcd-1abc-abcd-0123456789ab">01234567-abcd-1abc-abcd-0123456789ab</option></select><button class="btn btn-error">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/trash.svg">
            </div>
          </div>
          Delete consultation</button>
      </fieldset>
    </form>
  </body>
</html>

╔═ Consultation edit auth user does not exist ═╗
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

╔═ Consultation edit auth user exist ═╗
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
        <legend class="fieldset-legend">Consultation</legend><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/identification.svg">
            </div>
          </div>
          Id</label><select class="select" name="id" required="required"><option disabled selected>Id</option><option value="01234567-abcd-1abc-abcd-0123456789ab">01234567-abcd-1abc-abcd-0123456789ab</option><option value="01234567-abcd-1abc-abcd-0123456789ab">01234567-abcd-1abc-abcd-0123456789ab</option></select><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/identification.svg">
            </div>
          </div>
          User id</label><select class="select" name="userId" required="required"><option disabled selected>Id</option><option value="01234567-abcd-1abc-abcd-0123456789ab">John Doe (01234567-abcd-1abc-abcd-0123456789ab)</option><option value="76543210-dcba-cba1-dcba-ba9876543210">Jane Doe (76543210-dcba-cba1-dcba-ba9876543210)</option></select><label class="label">Symptoms</label><textarea class="input" name="symptoms" placeholder="Symptoms" required="required"></textarea>
        <p class="label">
          Symptoms are: 
          <br>
           - Anormal
          <br>
          - Antibody
          <br>
          - Cholesterol
          <br>
          - Glycohemoglobin
          <br>
          - Height
          <br>
          - Microalbuminuria
          <br>
          - Reaction
          <br>
          - Relapse
          <br>
          - Smoker
          <br>
          - Vertigo
          <br>
          - Weight
        </p>
        <label class="label">Notes</label><textarea class="input" name="notes" placeholder="Notes" required="required"></textarea><button class="btn btn-info">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/pencil.svg">
            </div>
          </div>
          Edit consultation</button>
      </fieldset>
    </form>
  </body>
</html>

╔═ Consultation edit auth user exist with error ═╗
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
        <legend class="fieldset-legend">Consultation</legend>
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
          Id</label><select class="select" name="id" required="required"><option disabled selected>Id</option><option value="01234567-abcd-1abc-abcd-0123456789ab">01234567-abcd-1abc-abcd-0123456789ab</option><option value="01234567-abcd-1abc-abcd-0123456789ab">01234567-abcd-1abc-abcd-0123456789ab</option></select><label class="label">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/identification.svg">
            </div>
          </div>
          User id</label><select class="select" name="userId" required="required"><option disabled selected>Id</option><option value="01234567-abcd-1abc-abcd-0123456789ab">John Doe (01234567-abcd-1abc-abcd-0123456789ab)</option><option value="76543210-dcba-cba1-dcba-ba9876543210">Jane Doe (76543210-dcba-cba1-dcba-ba9876543210)</option></select><label class="label">Symptoms</label><textarea class="input" name="symptoms" placeholder="Symptoms" required="required"></textarea>
        <p class="label">
          Symptoms are: 
          <br>
           - Anormal
          <br>
          - Antibody
          <br>
          - Cholesterol
          <br>
          - Glycohemoglobin
          <br>
          - Height
          <br>
          - Microalbuminuria
          <br>
          - Reaction
          <br>
          - Relapse
          <br>
          - Smoker
          <br>
          - Vertigo
          <br>
          - Weight
        </p>
        <label class="label">Notes</label><textarea class="input" name="notes" placeholder="Notes" required="required"></textarea><button class="btn btn-info">
          <div class="avatar">
            <div class="rounded w-8">
              <img src="/icons/outline/pencil.svg">
            </div>
          </div>
          Edit consultation</button>
      </fieldset>
    </form>
  </body>
</html>

╔═ [end of file] ═╗
