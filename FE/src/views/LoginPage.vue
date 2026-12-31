
<script setup>
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import { authService } from '../services/authService'

const router = useRouter()

// Selected user role
const userType = ref('branch')

// Form fields
const branchCode = ref('')
const userId = ref('')
const password = ref('')

const showPassword = ref(false)
const loading = ref(false)
const errorMessage = ref('')

// Role condition
const isBranchUser = computed(() => userType.value === 'branch')

// Change user role
function selectRole(role) {
  userType.value = role

  branchCode.value = ''
  userId.value = ''
  password.value = ''

  errorMessage.value = ''
}

// Login function

async function handleLogin() {
  errorMessage.value = ''

  if (isBranchUser.value && !branchCode.value.trim()) {
    errorMessage.value = 'Please enter Branch Code.'
    return
  }

  if (!userId.value.trim()) {
    errorMessage.value = 'Please enter User ID.'
    return
  }

  if (!password.value) {
    errorMessage.value = 'Please enter Password.'
    return
  }

  const credentials = {
    role: userType.value,
    ...(isBranchUser.value && {
      branchCode: branchCode.value.trim()
    }),
    userId: userId.value.trim(),
    password: password.value
  }

  loading.value = true

  try {
    const response = await authService.login(credentials)

    if (response.role === 'branch') {
      router.push('/branch/dashboard')
    } else if (response.role === 'helpdesk') {
      router.push('/helpdesk/dashboard')
    }

  } catch (error) {
    errorMessage.value = error.message

  } finally {
    loading.value = false
  }
}

</script>

<template>
  <div class="login-page">

    <!-- LEFT SIDE -->
    <section class="hero-section">

      <div class="hero-overlay"></div>

      <div class="hero-content">

        <div class="hero-brand">
          <span class="brand-symbol">DS</span>
          <span>Dynamic <strong>Sales</strong></span>
        </div>

        <div class="hero-caption">
          <h1>Building Relationships.</h1>
          <h1>Creating Opportunities.</h1>

          <p>
            A centralized platform for managing customer
            relationships and business opportunities.
          </p>
        </div>

        <div class="hero-footer">
          BANK AL HABIB LIMITED
        </div>

      </div>
    </section>

    <!-- RIGHT SIDE -->
    <section class="login-section">

      <div class="login-container">

        <!-- BRANDING -->
        <div class="login-brand">

          <div class="ds-logo">DS</div>

          <div class="brand-name">
            <span>Dynamic</span>
            <strong>Sales</strong>
          </div>

        </div>

        <!-- WELCOME -->
        <div class="welcome-text">
          <h2>Welcome Back</h2>
          <p>Please select your user type and sign in.</p>
        </div>

        <!-- ROLE SELECTION -->
        <div class="role-selection">

          <button
            type="button"
            class="role-button"
            :class="{ active: userType === 'branch' }"
            @click="selectRole('branch')"
          >
            <span>▣</span>
            Branch User
          </button>

          <button
            type="button"
            class="role-button"
            :class="{ active: userType === 'helpdesk' }"
            @click="selectRole('helpdesk')"
          >
            <span>◉</span>
            Help Desk
          </button>

        </div>

        <!-- LOGIN FORM -->
        <form @submit.prevent="handleLogin">

          <!-- BRANCH CODE -->
          <div v-if="isBranchUser" class="form-group">

            <label for="branchCode">Branch Code</label>

            <div class="input-wrapper">
              <span class="input-icon">⌂</span>

              <input
                id="branchCode"
                v-model="branchCode"
                type="text"
                placeholder="Enter Branch Code"
                autocomplete="organization"
              />
            </div>

          </div>

          <!-- USER ID -->
          <div class="form-group">

            <label for="userId">User ID</label>

            <div class="input-wrapper">
              <span class="input-icon">♙</span>

              <input
                id="userId"
                v-model="userId"
                type="text"
                placeholder="Enter User ID"
                autocomplete="username"
              />
            </div>

          </div>

          <!-- PASSWORD -->
          <div class="form-group">

            <label for="password">Password</label>

            <div class="input-wrapper">

              <span class="input-icon">▣</span>

              <input
                id="password"
                v-model="password"
                :type="showPassword ? 'text' : 'password'"
                placeholder="Enter Password"
                autocomplete="current-password"
              />

              <button
                type="button"
                class="password-toggle"
                @click="showPassword = !showPassword"
              >
                {{ showPassword ? 'Hide' : 'Show' }}
              </button>

            </div>

          </div>

          <!-- ERROR MESSAGE -->
          <div v-if="errorMessage" class="error-message">
            {{ errorMessage }}
          </div>

          <!-- LOGIN BUTTON -->
          <button
            type="submit"
            class="login-button"
            :disabled="loading"
          >
            {{ loading ? 'Signing In...' : 'Sign In →' }}
          </button>

        </form>

        <!-- FOOTER -->
        <div class="login-footer">
          <p>Authorized Personnel Only</p>
          <p>© Bank AL Habib Limited</p>
        </div>

      </div>

    </section>

  </div>
</template>

<style scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  background: #123B2A;
  font-family: 'Inter', sans-serif;
}

/* LEFT SECTION */

.hero-section {
  width: 65%;
  min-height: 100vh;
  position: relative;
  overflow: hidden;

  background:
    linear-gradient(
      120deg,
      rgba(0, 80, 45, 0.88),
      rgba(8, 48, 32, 0.90)
    ),
    url('/images/login-bg.jpg') center / cover no-repeat;

}

.hero-overlay {
  position: absolute;
  inset: 0;

  background: linear-gradient(
    0deg,
    rgba(5, 45, 28, 0.75),
    transparent 65%
  );
}

.hero-content {
  position: relative;
  z-index: 1;
  height: 100vh;
  padding: 55px 65px;

  display: flex;
  flex-direction: column;
  justify-content: space-between;

  color: white;
}

.hero-brand {
  display: flex;
  align-items: center;
  gap: 12px;
  font-size: 23px;
}

.brand-symbol {
  background: white;
  color: #142b48;
  padding: 9px;
  border-radius: 6px;
  font-weight: 800;
}

.hero-caption {
  margin-bottom: 55px;
}

.hero-caption h1 {
  font-size: clamp(25px, 3vw, 42px);
  line-height: 1.4;
}

.hero-caption p {
  margin-top: 17px;
  max-width: 450px;
  font-size: 14px;
  line-height: 1.8;
  color: #e2e8f0;
}

.hero-footer {
  font-size: 11px;
  letter-spacing: 2px;
  color: #d1d9e4;
}

/* RIGHT SECTION */

.login-section {
  width: 35%;
  min-width: 390px;
  min-height: 100vh;

  display: flex;
  align-items: center;
  justify-content: center;

  padding: 40px 35px;
  background: #123B2A;
  color: white;
}

.login-container {
  width: 100%;
  max-width: 390px;
}

.login-brand {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 12px;
  margin-bottom: 48px;
}

.ds-logo {
  background: white;
  color: #123B2A;
  font-size: 23px;
  font-weight: 800;
  padding: 10px;
  border-radius: 6px;
}

.brand-name {
  display: flex;
  flex-direction: column;
  font-size: 19px;
  line-height: 1.35;
}

.welcome-text {
  margin-bottom: 27px;
}

.welcome-text h2 {
  font-size: 25px;
  margin-bottom: 9px;
}

.welcome-text p {
  font-size: 12px;
  color: #aebdcd;
}

/* ROLE SELECTION */

.role-selection {
  display: flex;
  gap: 10px;
  margin-bottom: 28px;
}

.role-button {
  flex: 1;
  padding: 13px 8px;
  border: 1px solid #35664F;
  border-radius: 5px;
  background: transparent;
  color: #c5d0dc;
  font-size: 12px;
  font-weight: 600;
  cursor: pointer;
}

.role-button.active {
  background: #006B3F;
  color: white;
  border-color: #2E8B57;
}

/* INPUT FIELDS */

.form-group {
  margin-bottom: 21px;
}

.form-group label {
  display: block;
  font-size: 12px;
  font-weight: 600;
  color: #d7e0e9;
  margin-bottom: 9px;
}

/* Input container */
.input-wrapper {
  position: relative;
  width: 100%;
  display: flex;
  align-items: center;
}

/* Input icons */
.input-icon {
  position: absolute;
  left: 15px;
  top: 50%;
  transform: translateY(-50%);
  z-index: 2;
  color: #A8C5B3;
  font-size: 16px;
  line-height: 1;
  pointer-events: none;
}

/* All input fields */
.input-wrapper input {
  display: block;
  width: 100%;
  height: 52px;
  box-sizing: border-box;

  background: #194632;
  color: #ffffff;

  border: 1px solid #356B50;
  border-radius: 6px;

  padding: 14px 15px 14px 44px;

  outline: none;
  font-size: 14px;
  transition: all 0.2s ease;
}

.input-wrapper input::placeholder {
  color: #A8C5B3;
}

/* Focus state */
.input-wrapper input:focus {
  background: #1D5139;
  border-color: #55A879;
  box-shadow: 0 0 0 3px rgba(85, 168, 121, 0.15);
}

/* Password field: leave room for Show/Hide */
.input-wrapper input[type="password"],
.input-wrapper input[type="text"]#password {
  padding-right: 75px;
}

/* Password visibility button */
.password-toggle {
  position: absolute;
  right: 14px;
  top: 50%;
  transform: translateY(-50%);

  z-index: 3;

  border: none;
  background: transparent;
  color: #A8D5BB;

  font-size: 12px;
  font-weight: 500;

  cursor: pointer;
  padding: 5px;
  line-height: 1;
}

.password-toggle:hover {
  color: #ffffff;
}

/* Text selection */
.input-wrapper input::selection {
  background: #087443;
  color: #ffffff;
}

.input-wrapper input::-moz-selection {
  background: #087443;
  color: #ffffff;
}

/* Chrome autofill */
.input-wrapper input:-webkit-autofill,
.input-wrapper input:-webkit-autofill:hover,
.input-wrapper input:-webkit-autofill:focus {
  -webkit-text-fill-color: #ffffff;
  caret-color: #ffffff;
  -webkit-box-shadow: 0 0 0 1000px #194632 inset;
  border: 1px solid #356B50;
  transition: background-color 9999s ease-in-out 0s;
}

/* LOGIN BUTTON */

.login-button {
  width: 100%;
  height: 48px;
  border: none;
  border-radius: 5px;
  margin-top: 9px;
  background: white;
  color: #172c45;
  font-size: 13px;
  font-weight: 700;
  cursor: pointer;
}

.login-button:hover {
  background: #E8F5EE;
  color: #006B3F;
}

.login-button:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

/* MESSAGES */

.error-message {
  color: #ffb5b5;
  background: rgba(220, 50, 50, 0.13);
  padding: 11px;
  border-radius: 5px;
  margin-bottom: 15px;
  font-size: 11px;
}

/* FOOTER */

.login-footer {
  margin-top: 40px;
  text-align: center;
  color: #8799ac;
  font-size: 10px;
  line-height: 2;
}

/* RESPONSIVE */

@media (max-width: 850px) {
  .hero-section {
    display: none;
  }

  .login-section {
    width: 100%;
    min-width: 0;
    padding: 35px 24px;
  }

  .login-container {
    max-width: 420px;
  }
}
</style>
