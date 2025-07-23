╔═ Index with log-out ═╗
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
    <div class="flex flex-1 h-screen justify-center items-center place-items-center">
      <div class="card bg-base-100 w-96 place-items-center shadow-xl">
        <div class="card-body">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
          <p>Succesfully logged out</p>
          <div class="flex w-full">
            <div class="card rounded-box grid h-20 flex-grow place-items-center">
              <a class="btn btn-info" href="./log-in/" role="button">Log-in</a>
            </div>
            <div class="divider"></div>
            <div class="card rounded-box grid h-20 flex-grow place-items-center">
              <a class="btn btn-info" href="./sign-up/" role="button">Sign up</a>
            </div>
          </div>
        </div>
      </div>
    </div>
  </body>
</html>

╔═ Index without log-out ═╗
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
    <div class="flex flex-1 h-screen justify-center items-center place-items-center">
      <div class="card bg-base-100 w-96 place-items-center shadow-xl">
        <div class="card-body">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
          <div class="flex w-full">
            <div class="card rounded-box grid h-20 flex-grow place-items-center">
              <a class="btn btn-info" href="./log-in/" role="button">Log-in</a>
            </div>
            <div class="divider"></div>
            <div class="card rounded-box grid h-20 flex-grow place-items-center">
              <a class="btn btn-info" href="./sign-up/" role="button">Sign up</a>
            </div>
          </div>
        </div>
      </div>
    </div>
  </body>
</html>

╔═ Log-out ═╗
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
    <div class="flex flex-1 h-screen justify-center items-center place-items-center">
      <div class="card bg-base-100 w-96 place-items-center shadow-xl">
        <div class="card-body">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
          <p>Are you sure you want to log-out?</p>
          <form action="./" class="flex flex-col items-center space-y-2" method="post">
            <div class="flex w-full">
              <div class="card rounded-box grid h-20 flex-grow place-items-center">
                <button class="btn btn-info">Log-out</button>
              </div>
              <div class="divider"></div>
              <div class="card rounded-box grid h-20 flex-grow place-items-center">
                <a class="btn btn-neutral" href="/" role="button">Maybe not</a>
              </div>
            </div>
          </form>
        </div>
      </div>
    </div>
  </body>
</html>

╔═ Login with error ═╗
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
    <div class="flex flex-1 h-screen justify-center items-center place-items-center">
      <div class="card bg-base-100 w-96 place-items-center shadow-xl">
        <div class="card-body">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
          <form action="./" class="flex flex-col items-center space-y-2" method="post">
            <fieldset class="fieldset bg-base-200 border-base-300 rounded-box w-xs border space-y-1 p-4">
              <legend class="fieldset-legend">User</legend>
              <div class="alert alert-warning null" role="alert">
                <div class="avatar">
                  <div class="rounded w-8">
                    <img src="/icons/outline/exclamation-triangle.svg">
                  </div>
                </div>
                <p>Invalid username and/or password.</p>
              </div>
              <label class="label">
                <div class="avatar">
                  <div class="rounded w-8">
                    <img src="/icons/outline/identification.svg">
                  </div>
                </div>
                Id</label><input class="input" name="username" placeholder="Id" required="required" type="text"><label class="label">
                <div class="avatar">
                  <div class="rounded w-8">
                    <img src="/icons/outline/key.svg">
                  </div>
                </div>
                Password</label><input class="input" name="password" placeholder="Password" required="required" type="password"><button class="btn btn-info">Log-in</button>
            </fieldset>
            <div class="card-actions flex-1 flex-col items-center space-y-1 py-1">
              <a class="btn btn-link" href="../sign-up/" role="button">No account? Sign-up</a>
            </div>
          </form>
        </div>
      </div>
    </div>
  </body>
</html>

╔═ Login without error ═╗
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
    <div class="flex flex-1 h-screen justify-center items-center place-items-center">
      <div class="card bg-base-100 w-96 place-items-center shadow-xl">
        <div class="card-body">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
          <form action="./" class="flex flex-col items-center space-y-2" method="post">
            <fieldset class="fieldset bg-base-200 border-base-300 rounded-box w-xs border space-y-1 p-4">
              <legend class="fieldset-legend">User</legend><label class="label">
                <div class="avatar">
                  <div class="rounded w-8">
                    <img src="/icons/outline/identification.svg">
                  </div>
                </div>
                Id</label><input class="input" name="username" placeholder="Id" required="required" type="text"><label class="label">
                <div class="avatar">
                  <div class="rounded w-8">
                    <img src="/icons/outline/key.svg">
                  </div>
                </div>
                Password</label><input class="input" name="password" placeholder="Password" required="required" type="password"><button class="btn btn-info">Log-in</button>
            </fieldset>
            <div class="card-actions flex-1 flex-col items-center space-y-1 py-1">
              <a class="btn btn-link" href="../sign-up/" role="button">No account? Sign-up</a>
            </div>
          </form>
        </div>
      </div>
    </div>
  </body>
</html>

╔═ Signup with error ═╗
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
    <div class="flex flex-1 h-screen justify-center items-center place-items-center">
      <div class="card bg-base-100 w-96 place-items-center shadow-xl">
        <div class="card-body">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
          <form action="./" class="flex flex-col items-center space-y-2" method="post">
            <fieldset class="fieldset bg-base-200 border-base-300 rounded-box w-xs border space-y-1 p-4">
              <legend class="fieldset-legend">User</legend><script>
                            let signupError = {"type":"com.medilabosolutions.errors.EErrorCrud.AlreadyExist","error":"EErrorCrud$AlreadyExist","status":"BAD_REQUEST","value":{"id":"01234567-abcd-1abc-abcd-0123456789ab"},"message":"Item '01234567-abcd-1abc-abcd-0123456789ab' already exist."}
                            console.log(`Server error: \n${JSON.stringify(signupError, null, 4)}`)
                        </script>
              <div class="alert alert-warning null" role="alert">
                <div class="avatar">
                  <div class="rounded w-8">
                    <img src="/icons/outline/exclamation-triangle.svg">
                  </div>
                </div>
                <div>
                  <p>Could not create the user.</p>
                  <br>
                  <p>Invalid inputs on fields.</p>
                </div>
              </div>
              <label class="label">
                <div class="avatar">
                  <div class="rounded w-8">
                    <img src="/icons/outline/user.svg">
                  </div>
                </div>
                Surname</label><input class="input" name="surname" placeholder="Surname" required="required" type="text"><label class="label">Name</label><input class="input" name="name" placeholder="Name" required="required" type="text"><label class="Label">Role</label><input class="input" disabled name="role" required="required" value="Patient"><input class="input" name="role" required="required" type="hidden" value="Patient"><label class="label">
                <div class="avatar">
                  <div class="rounded w-8">
                    <img src="/icons/outline/key.svg">
                  </div>
                </div>
                Password</label><input class="input" name="password" placeholder="Password" required="required" type="password"><label class="label">
                <div class="avatar">
                  <div class="rounded w-8">
                    <img src="/icons/outline/cake.svg">
                  </div>
                </div>
                Birthday</label><input class="input" name="birthday" placeholder="Birthday" required="required" type="date"><label class="label">Gender</label>
              <div class="flex justify-around">
                <div class="space-x-2">
                  <label for="radioMan">Man</label><input class="radio" id="radioMan" name="gender" required="required" type="radio" value="Man">
                </div>
                <div class="space-x-2">
                  <label for="radioWoman">Woman</label><input class="radio" id="radioWoman" name="gender" required="required" type="radio" value="Woman">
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
              </label><input class="input" name="address" placeholder="Address" type="text"><label class="label">
                <div class="avatar">
                  <div class="rounded w-8">
                    <img src="/icons/outline/phone.svg">
                  </div>
                </div>
                PhoneNumber
                <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
              </label><input class="input" name="phoneNumber" pattern="^(\d{3}-){2}\d{4}$" placeholder="111-222-3333" type="tel"><button class="btn btn-info">Sign up</button>
            </fieldset>
            <a class="btn btn-link" href="../log-in/" role="button">Already have an account? Log-in</a>
          </form>
        </div>
      </div>
    </div>
  </body>
</html>

╔═ Signup without error ═╗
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
    <div class="flex flex-1 h-screen justify-center items-center place-items-center">
      <div class="card bg-base-100 w-96 place-items-center shadow-xl">
        <div class="card-body">
          <h2 class="card-title bg-warning rounded flex items-center justify-center p-2">MediLabo Solutions</h2>
          <form action="./" class="flex flex-col items-center space-y-2" method="post">
            <fieldset class="fieldset bg-base-200 border-base-300 rounded-box w-xs border space-y-1 p-4">
              <legend class="fieldset-legend">User</legend><label class="label">
                <div class="avatar">
                  <div class="rounded w-8">
                    <img src="/icons/outline/user.svg">
                  </div>
                </div>
                Surname</label><input class="input" name="surname" placeholder="Surname" required="required" type="text"><label class="label">Name</label><input class="input" name="name" placeholder="Name" required="required" type="text"><label class="Label">Role</label><input class="input" disabled name="role" required="required" value="Patient"><input class="input" name="role" required="required" type="hidden" value="Patient"><label class="label">
                <div class="avatar">
                  <div class="rounded w-8">
                    <img src="/icons/outline/key.svg">
                  </div>
                </div>
                Password</label><input class="input" name="password" placeholder="Password" required="required" type="password"><label class="label">
                <div class="avatar">
                  <div class="rounded w-8">
                    <img src="/icons/outline/cake.svg">
                  </div>
                </div>
                Birthday</label><input class="input" name="birthday" placeholder="Birthday" required="required" type="date"><label class="label">Gender</label>
              <div class="flex justify-around">
                <div class="space-x-2">
                  <label for="radioMan">Man</label><input class="radio" id="radioMan" name="gender" required="required" type="radio" value="Man">
                </div>
                <div class="space-x-2">
                  <label for="radioWoman">Woman</label><input class="radio" id="radioWoman" name="gender" required="required" type="radio" value="Woman">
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
              </label><input class="input" name="address" placeholder="Address" type="text"><label class="label">
                <div class="avatar">
                  <div class="rounded w-8">
                    <img src="/icons/outline/phone.svg">
                  </div>
                </div>
                PhoneNumber
                <p class="badge badge-neutral badge-xs grow-0 px-4">Optional</p>
              </label><input class="input" name="phoneNumber" pattern="^(\d{3}-){2}\d{4}$" placeholder="111-222-3333" type="tel"><button class="btn btn-info">Sign up</button>
            </fieldset>
            <a class="btn btn-link" href="../log-in/" role="button">Already have an account? Log-in</a>
          </form>
        </div>
      </div>
    </div>
  </body>
</html>

╔═ [end of file] ═╗
